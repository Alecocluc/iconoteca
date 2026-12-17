package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MultilineChart: ImageVector
    get() {
        if (_MultilineChart != null) {
            return _MultilineChart!!
        }
        _MultilineChart = ImageVector.Builder(
            name = "MultilineChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(122f, 739f)
                lineTo(80f, 696f)
                lineTo(376f, 400f)
                lineTo(541f, 566f)
                lineTo(680f, 410f)
                quadTo(620f, 341f, 544.5f, 301.5f)
                quadTo(469f, 262f, 378f, 262f)
                quadTo(306f, 262f, 240.5f, 288f)
                quadTo(175f, 314f, 122f, 361f)
                lineTo(80f, 318f)
                quadTo(142f, 262f, 217.5f, 232f)
                quadTo(293f, 202f, 378f, 202f)
                quadTo(478f, 202f, 565.5f, 245.5f)
                quadTo(653f, 289f, 719f, 366f)
                lineTo(839f, 230f)
                lineTo(880f, 274f)
                lineTo(756f, 415f)
                quadTo(790f, 466f, 811f, 530.5f)
                quadTo(832f, 595f, 842f, 664f)
                lineTo(782f, 664f)
                quadTo(776f, 611f, 758.5f, 561f)
                quadTo(741f, 511f, 713f, 463f)
                lineTo(544f, 653f)
                lineTo(376f, 485f)
                lineTo(122f, 739f)
                close()
            }
        }.build()
        return _MultilineChart!!
    }

@Suppress("ObjectPropertyName")
private var _MultilineChart: ImageVector? = null
