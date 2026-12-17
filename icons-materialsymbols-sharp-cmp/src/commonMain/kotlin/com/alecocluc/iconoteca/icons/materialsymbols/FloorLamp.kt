package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FloorLamp: ImageVector
    get() {
        if (_FloorLamp != null) {
            return _FloorLamp!!
        }
        _FloorLamp = ImageVector.Builder(
            name = "FloorLamp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(451f, 760f)
                lineTo(451f, 440f)
                lineTo(187f, 440f)
                lineTo(298f, 80f)
                lineTo(664f, 80f)
                lineTo(775f, 440f)
                lineTo(511f, 440f)
                lineTo(511f, 760f)
                lineTo(451f, 760f)
                close()
                moveTo(268f, 380f)
                lineTo(694f, 380f)
                lineTo(620f, 140f)
                lineTo(342f, 140f)
                lineTo(268f, 380f)
                close()
                moveTo(331f, 880f)
                lineTo(331f, 820f)
                lineTo(631f, 820f)
                lineTo(631f, 880f)
                lineTo(331f, 880f)
                close()
                moveTo(481f, 260f)
                close()
            }
        }.build()
        return _FloorLamp!!
    }

@Suppress("ObjectPropertyName")
private var _FloorLamp: ImageVector? = null
