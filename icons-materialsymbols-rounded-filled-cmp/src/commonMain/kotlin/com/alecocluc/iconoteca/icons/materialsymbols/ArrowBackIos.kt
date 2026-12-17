package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowBackIos: ImageVector
    get() {
        if (_ArrowBackIos != null) {
            return _ArrowBackIos!!
        }
        _ArrowBackIos = ImageVector.Builder(
            name = "ArrowBackIos",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(113f, 480f)
                lineTo(428f, 795f)
                quadTo(439f, 806f, 439f, 822.5f)
                quadTo(439f, 839f, 428f, 851f)
                quadTo(416f, 863f, 399.5f, 863f)
                quadTo(383f, 863f, 371f, 851f)
                lineTo(42f, 522f)
                quadTo(33f, 513f, 29f, 502f)
                quadTo(25f, 491f, 25f, 480f)
                quadTo(25f, 469f, 29f, 458f)
                quadTo(33f, 447f, 42f, 438f)
                lineTo(372f, 108f)
                quadTo(384f, 96f, 400f, 96.5f)
                quadTo(416f, 97f, 428f, 109f)
                quadTo(439f, 121f, 439.5f, 137f)
                quadTo(440f, 153f, 428f, 165f)
                lineTo(113f, 480f)
                close()
            }
        }.build()
        return _ArrowBackIos!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBackIos: ImageVector? = null
