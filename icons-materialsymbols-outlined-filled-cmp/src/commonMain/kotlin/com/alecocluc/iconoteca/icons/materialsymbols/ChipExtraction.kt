package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ChipExtraction: ImageVector
    get() {
        if (_ChipExtraction != null) {
            return _ChipExtraction!!
        }
        _ChipExtraction = ImageVector.Builder(
            name = "ChipExtraction",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 839f)
                quadTo(405f, 839f, 339.5f, 810.5f)
                quadTo(274f, 782f, 225.5f, 733.5f)
                quadTo(177f, 685f, 148.5f, 619.5f)
                quadTo(120f, 554f, 120f, 479f)
                quadTo(120f, 404f, 148.5f, 338.5f)
                quadTo(177f, 273f, 225.5f, 224.5f)
                quadTo(274f, 176f, 339.5f, 147.5f)
                quadTo(405f, 119f, 480f, 119f)
                lineTo(480f, 179f)
                quadTo(356f, 179f, 268f, 267f)
                quadTo(180f, 355f, 180f, 479f)
                quadTo(180f, 604.36f, 268f, 691.68f)
                quadTo(356f, 779f, 480f, 779f)
                lineTo(480f, 839f)
                close()
                moveTo(653f, 666f)
                lineTo(611f, 623f)
                lineTo(724f, 510f)
                lineTo(360f, 510f)
                lineTo(360f, 450f)
                lineTo(724f, 450f)
                lineTo(611f, 336f)
                lineTo(653f, 294f)
                lineTo(839f, 480f)
                lineTo(653f, 666f)
                close()
            }
        }.build()
        return _ChipExtraction!!
    }

@Suppress("ObjectPropertyName")
private var _ChipExtraction: ImageVector? = null
