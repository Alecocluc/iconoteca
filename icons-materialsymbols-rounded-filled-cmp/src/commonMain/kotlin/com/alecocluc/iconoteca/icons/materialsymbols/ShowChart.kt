package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ShowChart: ImageVector
    get() {
        if (_ShowChart != null) {
            return _ShowChart!!
        }
        _ShowChart = ImageVector.Builder(
            name = "ShowChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(93f, 694f)
                quadTo(93f, 681f, 103f, 671f)
                lineTo(337f, 437f)
                quadTo(354f, 420f, 379.5f, 419.5f)
                quadTo(405f, 419f, 422f, 437f)
                lineTo(540f, 555f)
                lineTo(818f, 243f)
                quadTo(826f, 234f, 838.5f, 233f)
                quadTo(851f, 232f, 860f, 241f)
                quadTo(868f, 249f, 868.5f, 261f)
                quadTo(869f, 273f, 861f, 282f)
                lineTo(582f, 597f)
                quadTo(565f, 617f, 539f, 617.5f)
                quadTo(513f, 618f, 495f, 600f)
                lineTo(380f, 486f)
                lineTo(149f, 717f)
                quadTo(139f, 727f, 126f, 727f)
                quadTo(113f, 727f, 103f, 717f)
                quadTo(93f, 707f, 93f, 694f)
                close()
            }
        }.build()
        return _ShowChart!!
    }

@Suppress("ObjectPropertyName")
private var _ShowChart: ImageVector? = null
