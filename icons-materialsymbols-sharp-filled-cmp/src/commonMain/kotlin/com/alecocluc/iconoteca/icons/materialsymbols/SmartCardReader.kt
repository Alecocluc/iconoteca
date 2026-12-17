package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.SmartCardReader: ImageVector
    get() {
        if (_SmartCardReader != null) {
            return _SmartCardReader!!
        }
        _SmartCardReader = ImageVector.Builder(
            name = "SmartCardReader",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 700f)
                lineTo(880f, 700f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(203f, 620f)
                lineTo(203f, 80f)
                lineTo(757f, 80f)
                lineTo(757f, 620f)
                lineTo(203f, 620f)
                close()
                moveTo(323f, 551f)
                lineTo(346f, 551f)
                quadTo(387f, 551f, 411f, 508.92f)
                quadTo(435f, 466.85f, 435f, 398f)
                quadTo(435f, 328f, 411f, 286f)
                quadTo(387f, 244f, 346f, 244f)
                lineTo(323f, 244f)
                lineTo(323f, 551f)
                close()
                moveTo(561.8f, 469f)
                quadTo(591f, 469f, 612f, 448.2f)
                quadTo(633f, 427.41f, 633f, 398.2f)
                quadTo(633f, 369f, 612.2f, 348f)
                quadTo(591.41f, 327f, 562.2f, 327f)
                quadTo(533f, 327f, 512f, 347.8f)
                quadTo(491f, 368.59f, 491f, 397.8f)
                quadTo(491f, 427f, 511.8f, 448f)
                quadTo(532.59f, 469f, 561.8f, 469f)
                close()
            }
        }.build()
        return _SmartCardReader!!
    }

@Suppress("ObjectPropertyName")
private var _SmartCardReader: ImageVector? = null
