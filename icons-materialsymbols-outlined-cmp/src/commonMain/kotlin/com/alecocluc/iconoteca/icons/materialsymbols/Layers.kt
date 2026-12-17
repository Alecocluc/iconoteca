package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Layers: ImageVector
    get() {
        if (_Layers != null) {
            return _Layers!!
        }
        _Layers = ImageVector.Builder(
            name = "Layers",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 830f)
                lineTo(120f, 550f)
                lineTo(170f, 513f)
                lineTo(480f, 754f)
                lineTo(790f, 513f)
                lineTo(840f, 550f)
                lineTo(480f, 830f)
                close()
                moveTo(480f, 678f)
                lineTo(120f, 398f)
                lineTo(480f, 118f)
                lineTo(840f, 398f)
                lineTo(480f, 678f)
                close()
                moveTo(480f, 377f)
                close()
                moveTo(480f, 602f)
                lineTo(742f, 398f)
                lineTo(480f, 194f)
                lineTo(218f, 398f)
                lineTo(480f, 602f)
                close()
            }
        }.build()
        return _Layers!!
    }

@Suppress("ObjectPropertyName")
private var _Layers: ImageVector? = null
