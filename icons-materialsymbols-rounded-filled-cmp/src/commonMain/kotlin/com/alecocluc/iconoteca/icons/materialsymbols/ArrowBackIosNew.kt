package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowBackIosNew: ImageVector
    get() {
        if (_ArrowBackIosNew != null) {
            return _ArrowBackIosNew!!
        }
        _ArrowBackIosNew = ImageVector.Builder(
            name = "ArrowBackIosNew",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(368f, 480f)
                lineTo(683f, 795f)
                quadTo(694f, 806f, 694f, 822.5f)
                quadTo(694f, 839f, 683f, 851f)
                quadTo(671f, 863f, 654.5f, 863f)
                quadTo(638f, 863f, 626f, 851f)
                lineTo(297f, 522f)
                quadTo(288f, 513f, 284f, 502f)
                quadTo(280f, 491f, 280f, 480f)
                quadTo(280f, 469f, 284f, 458f)
                quadTo(288f, 447f, 297f, 438f)
                lineTo(627f, 108f)
                quadTo(639f, 96f, 655f, 96.5f)
                quadTo(671f, 97f, 683f, 109f)
                quadTo(694f, 121f, 694.5f, 137f)
                quadTo(695f, 153f, 683f, 165f)
                lineTo(368f, 480f)
                close()
            }
        }.build()
        return _ArrowBackIosNew!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBackIosNew: ImageVector? = null
