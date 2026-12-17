package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DeviceBand: ImageVector
    get() {
        if (_DeviceBand != null) {
            return _DeviceBand!!
        }
        _DeviceBand = ImageVector.Builder(
            name = "DeviceBand",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(323f, 880f)
                lineTo(323f, 346f)
                lineTo(283f, 346f)
                lineTo(283f, 244f)
                lineTo(323f, 244f)
                lineTo(323f, 80f)
                lineTo(638f, 80f)
                lineTo(638f, 244f)
                lineTo(679f, 244f)
                lineTo(679f, 346f)
                lineTo(638f, 346f)
                lineTo(638f, 880f)
                lineTo(323f, 880f)
                close()
                moveTo(383f, 325f)
                lineTo(383f, 820f)
                lineTo(578f, 820f)
                lineTo(578f, 325f)
                lineTo(383f, 325f)
                close()
                moveTo(383f, 265f)
                lineTo(578f, 265f)
                lineTo(578f, 140f)
                lineTo(383f, 140f)
                lineTo(383f, 265f)
                close()
                moveTo(383f, 325f)
                lineTo(578f, 325f)
                lineTo(383f, 325f)
                close()
                moveTo(383f, 265f)
                lineTo(578f, 265f)
                lineTo(383f, 265f)
                close()
            }
        }.build()
        return _DeviceBand!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceBand: ImageVector? = null
