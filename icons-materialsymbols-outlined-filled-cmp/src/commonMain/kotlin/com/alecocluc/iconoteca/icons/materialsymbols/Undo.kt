package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Undo: ImageVector
    get() {
        if (_Undo != null) {
            return _Undo!!
        }
        _Undo = ImageVector.Builder(
            name = "Undo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(259f, 760f)
                lineTo(259f, 700f)
                lineTo(569f, 700f)
                quadTo(639f, 700f, 689.5f, 653.5f)
                quadTo(740f, 607f, 740f, 538f)
                quadTo(740f, 469f, 689.5f, 422.5f)
                quadTo(639f, 376f, 569f, 376f)
                lineTo(274f, 376f)
                lineTo(388f, 490f)
                lineTo(346f, 532f)
                lineTo(160f, 346f)
                lineTo(346f, 160f)
                lineTo(388f, 202f)
                lineTo(274f, 316f)
                lineTo(568f, 316f)
                quadTo(663f, 316f, 731.5f, 380f)
                quadTo(800f, 444f, 800f, 538f)
                quadTo(800f, 632f, 731.5f, 696f)
                quadTo(663f, 760f, 568f, 760f)
                lineTo(259f, 760f)
                close()
            }
        }.build()
        return _Undo!!
    }

@Suppress("ObjectPropertyName")
private var _Undo: ImageVector? = null
