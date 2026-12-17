package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Flight: ImageVector
    get() {
        if (_Flight != null) {
            return _Flight!!
        }
        _Flight = ImageVector.Builder(
            name = "Flight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(285f, 880f)
                lineTo(285f, 797f)
                lineTo(409f, 711f)
                lineTo(409f, 539f)
                lineTo(80f, 672f)
                lineTo(80f, 570f)
                lineTo(409f, 339f)
                lineTo(409f, 151f)
                quadTo(409f, 122f, 430f, 101f)
                quadTo(451f, 80f, 480f, 80f)
                quadTo(509f, 80f, 530f, 101f)
                quadTo(551f, 122f, 551f, 151f)
                lineTo(551f, 339f)
                lineTo(880f, 570f)
                lineTo(880f, 672f)
                lineTo(551f, 539f)
                lineTo(551f, 711f)
                lineTo(674f, 797f)
                lineTo(674f, 880f)
                lineTo(480f, 821f)
                lineTo(285f, 880f)
                close()
            }
        }.build()
        return _Flight!!
    }

@Suppress("ObjectPropertyName")
private var _Flight: ImageVector? = null
