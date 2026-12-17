package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MultilineChart: ImageVector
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
                moveTo(842f, 664f)
                quadTo(842f, 677f, 833.5f, 685.5f)
                quadTo(825f, 694f, 812f, 694f)
                quadTo(799f, 694f, 790.5f, 685.5f)
                quadTo(782f, 677f, 782f, 664f)
                quadTo(776f, 611f, 758.5f, 561f)
                quadTo(741f, 511f, 713f, 463f)
                lineTo(586f, 605f)
                quadTo(569f, 625f, 543f, 625.5f)
                quadTo(517f, 626f, 499f, 608f)
                lineTo(376f, 485f)
                lineTo(143f, 718f)
                quadTo(134f, 727f, 122f, 726.5f)
                quadTo(110f, 726f, 101f, 717f)
                quadTo(93f, 708f, 92.5f, 696f)
                quadTo(92f, 684f, 101f, 675f)
                lineTo(333f, 443f)
                quadTo(350f, 426f, 375.5f, 425.5f)
                quadTo(401f, 425f, 418f, 443f)
                lineTo(541f, 566f)
                lineTo(680f, 410f)
                quadTo(620f, 341f, 544.5f, 301.5f)
                quadTo(469f, 262f, 378f, 262f)
                quadTo(306f, 262f, 240.5f, 288f)
                quadTo(175f, 314f, 122f, 361f)
                quadTo(117f, 365f, 112f, 367.5f)
                quadTo(107f, 370f, 101f, 370f)
                quadTo(88f, 370f, 79.5f, 361f)
                quadTo(71f, 352f, 71f, 339f)
                quadTo(71f, 333f, 73f, 327.5f)
                quadTo(75f, 322f, 80f, 318f)
                quadTo(141f, 263f, 217.5f, 232.5f)
                quadTo(294f, 202f, 378f, 202f)
                quadTo(478f, 202f, 565.5f, 245.5f)
                quadTo(653f, 289f, 719f, 366f)
                lineTo(817f, 255f)
                quadTo(826f, 245f, 839.5f, 244.5f)
                quadTo(853f, 244f, 862f, 254f)
                quadTo(870f, 262f, 870f, 273.5f)
                quadTo(870f, 285f, 862f, 294f)
                lineTo(756f, 415f)
                quadTo(783f, 457f, 812.5f, 536f)
                quadTo(842f, 615f, 842f, 664f)
                close()
            }
        }.build()
        return _MultilineChart!!
    }

@Suppress("ObjectPropertyName")
private var _MultilineChart: ImageVector? = null
