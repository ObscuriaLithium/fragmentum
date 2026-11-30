package dev.obscuria.fragmentum.config.dsl

import dev.isxander.yacl3.api.Binding
import dev.isxander.yacl3.api.ButtonOption
import dev.isxander.yacl3.api.LabelOption
import dev.isxander.yacl3.api.ListOption
import dev.isxander.yacl3.api.Option
import dev.isxander.yacl3.api.OptionDescription
import dev.isxander.yacl3.api.OptionFlag
import dev.isxander.yacl3.api.OptionGroup
import dev.isxander.yacl3.api.controller.BooleanControllerBuilder
import dev.isxander.yacl3.api.controller.ColorControllerBuilder
import dev.isxander.yacl3.api.controller.ControllerBuilder
import dev.isxander.yacl3.api.controller.DoubleFieldControllerBuilder
import dev.isxander.yacl3.api.controller.DoubleSliderControllerBuilder
import dev.isxander.yacl3.api.controller.DropdownStringControllerBuilder
import dev.isxander.yacl3.api.controller.EnumControllerBuilder
import dev.isxander.yacl3.api.controller.IntegerFieldControllerBuilder
import dev.isxander.yacl3.api.controller.IntegerSliderControllerBuilder
import dev.isxander.yacl3.api.controller.StringControllerBuilder
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder
import dev.obscuria.fragmentum.api.config.dsl.ConfigContext
import dev.obscuria.fragmentum.api.config.dsl.ConfigFlag
import dev.obscuria.fragmentum.api.config.dsl.DescriptionModel
import dev.obscuria.fragmentum.api.config.dsl.GroupEntry
import dev.obscuria.fragmentum.api.config.dsl.OptionEntry
import dev.obscuria.fragmentum.api.config.dsl.widget.BooleanToggleWidget
import dev.obscuria.fragmentum.api.config.dsl.widget.ButtonWidget
import dev.obscuria.fragmentum.api.config.dsl.widget.CheckBoxWidget
import dev.obscuria.fragmentum.api.config.dsl.widget.ColorWidget
import dev.obscuria.fragmentum.api.config.dsl.widget.DoubleFieldWidget
import dev.obscuria.fragmentum.api.config.dsl.widget.DoubleSliderWidget
import dev.obscuria.fragmentum.api.config.dsl.widget.DropdownStringListWidget
import dev.obscuria.fragmentum.api.config.dsl.widget.DropdownStringWidget
import dev.obscuria.fragmentum.api.config.dsl.widget.EnumCycleWidget
import dev.obscuria.fragmentum.api.config.dsl.widget.IntFieldWidget
import dev.obscuria.fragmentum.api.config.dsl.widget.IntSliderWidget
import dev.obscuria.fragmentum.api.config.dsl.widget.LabelWidget
import dev.obscuria.fragmentum.api.config.dsl.widget.ListWidget
import dev.obscuria.fragmentum.api.config.dsl.widget.StringFieldWidget
import dev.obscuria.fragmentum.api.config.dsl.widget.StringListWidget
import dev.obscuria.fragmentum.api.config.dsl.widget.ValueWidget
import org.jetbrains.annotations.ApiStatus

@ApiStatus.Internal
internal object YaclWidgets {

	@Suppress("UNCHECKED_CAST")
	fun option(entry: OptionEntry, ctx: ConfigContext): Option<*> = when (entry) {
		is CheckBoxWidget -> value(entry, ctx) { option ->
			TickBoxControllerBuilder.create(option)
		}

		is BooleanToggleWidget -> value(entry, ctx) { option ->
			val builder = BooleanControllerBuilder.create(option).coloured(entry.coloured)
			entry.formatter?.let { format -> builder.formatValue { format(it) } }
			builder
		}

		is StringFieldWidget -> value(entry, ctx) { option ->
			StringControllerBuilder.create(option)
		}

		is IntFieldWidget -> value(entry, ctx) { option ->
			val builder = IntegerFieldControllerBuilder.create(option)
			entry.min?.let { builder.min(it) }
			entry.max?.let { builder.max(it) }
			entry.formatter?.let { format -> builder.formatValue { format(it) } }
			builder
		}

		is DoubleFieldWidget -> value(entry, ctx) { option ->
			val builder = DoubleFieldControllerBuilder.create(option)
			entry.min?.let { builder.min(it) }
			entry.max?.let { builder.max(it) }
			entry.formatter?.let { format -> builder.formatValue { format(it) } }
			builder
		}

		is IntSliderWidget -> value(entry, ctx) { option ->
			val min = checkNotNull(entry.min) { "Slider '${entry.configurable.name}' has no min value" }
			val max = checkNotNull(entry.max) { "Slider '${entry.configurable.name}' has no max value" }
			IntegerSliderControllerBuilder.create(option)
				.step(entry.step).range(min, max)
				.formatValue(entry.formatter::formatInt)
		}

		is DoubleSliderWidget -> value(entry, ctx) { option ->
			val lo = checkNotNull(entry.min) { "Slider '${entry.configurable.name}' has no min value" }
			val hi = checkNotNull(entry.max) { "Slider '${entry.configurable.name}' has no max value" }
			DoubleSliderControllerBuilder.create(option)
				.step(entry.step).range(lo, hi)
				.formatValue(entry.formatter::format)
		}

		is DropdownStringWidget -> value(entry, ctx) { option ->
			DropdownStringControllerBuilder.create(option)
				.values(entry.valuesProvider())
				.allowAnyValue(entry.allowAnyValue)
				.allowEmptyValue(entry.allowEmptyValue)
		}

		is ColorWidget -> value(entry, ctx) { option ->
			ColorControllerBuilder.create(option).allowAlpha(entry.allowAlpha)
		}

		is EnumCycleWidget<*> -> enumOption(entry as EnumCycleWidget<ErasedEnum>, ctx)
		is ButtonWidget -> button(entry, ctx)
		is LabelWidget -> LabelOption.create(entry.resolveText(ctx))
		else -> YaclBackend.unsupported(entry)
	}

	fun list(entry: GroupEntry, ctx: ConfigContext): OptionGroup = when (entry) {
		is StringListWidget -> listOption(entry, ctx) { StringControllerBuilder.create(it) }
		is DropdownStringListWidget -> listOption(entry, ctx) { option ->
			DropdownStringControllerBuilder.create(option)
				.values(entry.valuesProvider())
				.allowAnyValue(entry.allowAnyValue)
				.allowEmptyValue(entry.allowEmptyValue)
		}

		else -> YaclBackend.unsupported(entry)
	}

	fun description(model: DescriptionModel): OptionDescription {
		val builder = OptionDescription.createBuilder()
		if (model.lines.isNotEmpty()) builder.text(model.lines)
		model.webpImage?.let { builder.webpImage(it) }
		model.staticImage?.let { builder.image(it.location, it.width, it.height) }
		return builder.build()
	}

	private enum class ErasedEnum

	private fun <E : Enum<E>> enumOption(widget: EnumCycleWidget<E>, ctx: ConfigContext): Option<E> {
		return value(widget, ctx) { option ->
			val builder = EnumControllerBuilder.create(option).enumClass(widget.enumClass)
			widget.formatter?.let { format -> builder.formatValue { format(it) } }
			builder
		}
	}

	private fun <T : Any> value(
		widget: ValueWidget<T>,
		ctx: ConfigContext,
		controller: (Option<T>) -> ControllerBuilder<T>
	): Option<T> {
		val builder = Option.createBuilder<T>()
		builder.name(widget.resolveName(ctx))
		widget.resolveDescription(ctx)?.let { builder.description(description(it)) }
		val configurable = widget.configurable
		builder.binding(Binding.generic(configurable.default, configurable::get, configurable::set))
		builder.controller { controller(it) }
		builder.available(widget.available)
		if (widget.instant) builder.instant(true)
		if (widget.flags.isNotEmpty()) builder.flag(*flags(widget.flags))
		return builder.build()
	}

	private fun <T : Any> listOption(
		widget: ListWidget<T>,
		ctx: ConfigContext,
		controller: (Option<T>) -> ControllerBuilder<T>
	): ListOption<T> {
		val builder = ListOption.createBuilder<T>()
		builder.name(widget.resolveName(ctx))
		widget.resolveDescription(ctx)?.let { builder.description(description(it)) }
		builder.initial(widget.initial)
		val configurable = widget.configurable
		builder.binding(Binding.generic(configurable.default, configurable::get, configurable::set))
		builder.controller { controller(it) }
		builder.available(widget.available)
		widget.collapsed?.let { builder.collapsed(it) }
		widget.minEntries?.let { builder.minimumNumberOfEntries(it) }
		widget.maxEntries?.let { builder.maximumNumberOfEntries(it) }
		widget.insertAtEnd?.let { builder.insertEntriesAtEnd(it) }
		if (widget.flags.isNotEmpty()) builder.flag(*flags(widget.flags))
		return builder.build()
	}

	private fun button(widget: ButtonWidget, ctx: ConfigContext): ButtonOption {
		val builder = ButtonOption.createBuilder()
		builder.name(widget.resolveName(ctx))
		widget.resolveDescription(ctx)?.let { builder.description(description(it)) }
		widget.text?.let { builder.text(it) }
		builder.action { screen, _ -> widget.click(screen) }
		builder.available(widget.available)
		return builder.build()
	}

	private fun flags(flags: Set<ConfigFlag>): Array<OptionFlag> {
		return flags.map {
			when (it) {
				ConfigFlag.GAME_RESTART -> OptionFlag.GAME_RESTART
				ConfigFlag.RELOAD_CHUNKS -> OptionFlag.RELOAD_CHUNKS
				ConfigFlag.WORLD_RENDER_UPDATE -> OptionFlag.WORLD_RENDER_UPDATE
				ConfigFlag.ASSET_RELOAD -> OptionFlag.ASSET_RELOAD
			}
		}.toTypedArray()
	}
}
