package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DualScreen: ImageVector
    get() {
        if (_DualScreen != null) {
            return _DualScreen!!
        }
        _DualScreen = ImageVector.Builder(
            name = "DualScreen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 718f)
                lineTo(500f, 830f)
                lineTo(500f, 242f)
                lineTo(220f, 130f)
                lineTo(220f, 718f)
                close()
                moveTo(160f, 758f)
                lineTo(160f, 80f)
                lineTo(220f, 80f)
                lineTo(560f, 200f)
                lineTo(560f, 918f)
                lineTo(160f, 758f)
                close()
                moveTo(500f, 760f)
                lineTo(500f, 700f)
                lineTo(740f, 700f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 760f)
                lineTo(500f, 760f)
                close()
                moveTo(220f, 718f)
                lineTo(220f, 130f)
                lineTo(220f, 718f)
                close()
            }
        }.build()
        return _DualScreen!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreen: ImageVector? = null
