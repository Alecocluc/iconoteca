package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Redo: ImageVector
    get() {
        if (_Redo != null) {
            return _Redo!!
        }
        _Redo = ImageVector.Builder(
            name = "Redo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(392f, 760f)
                quadTo(297f, 760f, 228.5f, 696f)
                quadTo(160f, 632f, 160f, 538f)
                quadTo(160f, 444f, 228.5f, 380f)
                quadTo(297f, 316f, 392f, 316f)
                lineTo(686f, 316f)
                lineTo(572f, 202f)
                lineTo(614f, 160f)
                lineTo(800f, 346f)
                lineTo(614f, 532f)
                lineTo(572f, 490f)
                lineTo(686f, 376f)
                lineTo(391f, 376f)
                quadTo(321f, 376f, 270.5f, 422.5f)
                quadTo(220f, 469f, 220f, 538f)
                quadTo(220f, 607f, 270.5f, 653.5f)
                quadTo(321f, 700f, 391f, 700f)
                lineTo(701f, 700f)
                lineTo(701f, 760f)
                lineTo(392f, 760f)
                close()
            }
        }.build()
        return _Redo!!
    }

@Suppress("ObjectPropertyName")
private var _Redo: ImageVector? = null
