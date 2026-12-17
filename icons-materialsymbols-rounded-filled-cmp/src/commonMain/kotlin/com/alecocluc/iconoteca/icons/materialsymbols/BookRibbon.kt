package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BookRibbon: ImageVector
    get() {
        if (_BookRibbon != null) {
            return _BookRibbon!!
        }
        _BookRibbon = ImageVector.Builder(
            name = "BookRibbon",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 709f)
                lineTo(40f, 246f)
                quadTo(40f, 231f, 47f, 218.5f)
                quadTo(54f, 206f, 68f, 199f)
                quadTo(110f, 179f, 155.5f, 169.5f)
                quadTo(201f, 160f, 248f, 160f)
                quadTo(323f, 160f, 378.5f, 179.5f)
                quadTo(434f, 199f, 494f, 237f)
                quadTo(502f, 242f, 507f, 250.5f)
                quadTo(512f, 259f, 512f, 270f)
                lineTo(512f, 710f)
                quadTo(562f, 685f, 610f, 672.5f)
                quadTo(658f, 660f, 712f, 660f)
                quadTo(750f, 660f, 790.5f, 666f)
                quadTo(831f, 672f, 860f, 682f)
                lineTo(860f, 216f)
                quadTo(860f, 203f, 868.5f, 194.5f)
                quadTo(877f, 186f, 890f, 186f)
                quadTo(903f, 186f, 911.5f, 194.5f)
                quadTo(920f, 203f, 920f, 216f)
                lineTo(920f, 709f)
                quadTo(920f, 737f, 897.5f, 751.5f)
                quadTo(875f, 766f, 853f, 752f)
                quadTo(819f, 738f, 784f, 729.5f)
                quadTo(749f, 721f, 712f, 721f)
                quadTo(657f, 721f, 605.5f, 737.5f)
                quadTo(554f, 754f, 508f, 783f)
                quadTo(502f, 787f, 495.5f, 788.5f)
                quadTo(489f, 790f, 482f, 790f)
                quadTo(475f, 790f, 468.5f, 788.5f)
                quadTo(462f, 787f, 456f, 783f)
                quadTo(409f, 754f, 356.5f, 737.5f)
                quadTo(304f, 721f, 248f, 721f)
                quadTo(211f, 721f, 176f, 730f)
                quadTo(141f, 739f, 106f, 752f)
                quadTo(83f, 763f, 61.5f, 749f)
                quadTo(40f, 735f, 40f, 709f)
                close()
                moveTo(612f, 542f)
                lineTo(612f, 152f)
                quadTo(612f, 142f, 617.5f, 134f)
                quadTo(623f, 126f, 632f, 123f)
                lineTo(730f, 90f)
                quadTo(741f, 86f, 750.5f, 93f)
                quadTo(760f, 100f, 760f, 111f)
                lineTo(760f, 503f)
                quadTo(760f, 513f, 754f, 521f)
                quadTo(748f, 529f, 739f, 532f)
                lineTo(641f, 563f)
                quadTo(630f, 567f, 621f, 560f)
                quadTo(612f, 553f, 612f, 542f)
                close()
            }
        }.build()
        return _BookRibbon!!
    }

@Suppress("ObjectPropertyName")
private var _BookRibbon: ImageVector? = null
