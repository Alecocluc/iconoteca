package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AirplanemodeInactive: ImageVector
    get() {
        if (_AirplanemodeInactive != null) {
            return _AirplanemodeInactive!!
        }
        _AirplanemodeInactive = ImageVector.Builder(
            name = "AirplanemodeInactive",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(880f, 672f)
                lineTo(648f, 578f)
                lineTo(409f, 339f)
                lineTo(409f, 151f)
                quadTo(409f, 122f, 430f, 101f)
                quadTo(451f, 80f, 480f, 80f)
                quadTo(509f, 80f, 530f, 101f)
                quadTo(551f, 122f, 551f, 151f)
                lineTo(551f, 339f)
                lineTo(880f, 570f)
                lineTo(880f, 672f)
                close()
                moveTo(480f, 821f)
                lineTo(285f, 880f)
                lineTo(285f, 797f)
                lineTo(409f, 711f)
                lineTo(409f, 539f)
                lineTo(80f, 672f)
                lineTo(80f, 570f)
                lineTo(310f, 408f)
                lineTo(56f, 154f)
                lineTo(98f, 112f)
                lineTo(848f, 863f)
                lineTo(806f, 904f)
                lineTo(551f, 649f)
                lineTo(551f, 711f)
                lineTo(674f, 797f)
                lineTo(674f, 880f)
                lineTo(480f, 821f)
                close()
            }
        }.build()
        return _AirplanemodeInactive!!
    }

@Suppress("ObjectPropertyName")
private var _AirplanemodeInactive: ImageVector? = null
