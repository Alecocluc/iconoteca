package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LayersClear: ImageVector
    get() {
        if (_LayersClear != null) {
            return _LayersClear!!
        }
        _LayersClear = ImageVector.Builder(
            name = "LayersClear",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(650f, 545f)
                lineTo(608f, 503f)
                lineTo(742f, 398f)
                lineTo(480f, 194f)
                lineTo(378f, 273f)
                lineTo(335f, 230f)
                lineTo(480f, 118f)
                lineTo(840f, 398f)
                lineTo(650f, 545f)
                close()
                moveTo(736f, 631f)
                lineTo(693f, 588f)
                lineTo(790f, 513f)
                lineTo(840f, 550f)
                lineTo(736f, 631f)
                close()
                moveTo(830f, 895f)
                lineTo(641f, 705f)
                lineTo(480f, 830f)
                lineTo(120f, 550f)
                lineTo(170f, 513f)
                lineTo(480f, 754f)
                lineTo(598f, 662f)
                lineTo(555f, 619f)
                lineTo(480f, 678f)
                lineTo(120f, 398f)
                lineTo(240f, 304f)
                lineTo(73f, 138f)
                lineTo(116f, 95f)
                lineTo(873f, 852f)
                lineTo(830f, 895f)
                close()
                moveTo(493f, 388f)
                close()
            }
        }.build()
        return _LayersClear!!
    }

@Suppress("ObjectPropertyName")
private var _LayersClear: ImageVector? = null
