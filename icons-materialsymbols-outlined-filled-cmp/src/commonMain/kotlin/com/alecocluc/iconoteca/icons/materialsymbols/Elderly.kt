package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Elderly: ImageVector
    get() {
        if (_Elderly != null) {
            return _Elderly!!
        }
        _Elderly = ImageVector.Builder(
            name = "Elderly",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 920f)
                lineTo(272f, 884f)
                lineTo(376f, 745f)
                lineTo(368f, 554f)
                quadTo(366f, 502f, 373.5f, 444.5f)
                quadTo(381f, 387f, 397f, 343f)
                lineTo(300f, 399f)
                lineTo(300f, 510f)
                lineTo(240f, 510f)
                lineTo(240f, 364f)
                lineTo(407f, 268f)
                quadTo(424f, 258f, 439.5f, 253f)
                quadTo(455f, 248f, 469f, 248f)
                quadTo(496f, 248f, 517.5f, 269f)
                quadTo(539f, 290f, 559f, 335f)
                quadTo(579f, 381f, 618f, 410.5f)
                quadTo(657f, 440f, 712f, 457f)
                quadTo(719f, 453f, 725.5f, 451.5f)
                quadTo(732f, 450f, 739f, 450f)
                quadTo(762f, 450f, 781f, 468.5f)
                quadTo(800f, 487f, 800f, 510f)
                lineTo(800f, 920f)
                lineTo(770f, 920f)
                lineTo(770f, 510f)
                quadTo(770f, 498f, 761f, 489f)
                quadTo(752f, 480f, 740f, 480f)
                quadTo(728f, 480f, 719f, 489f)
                quadTo(710f, 498f, 710f, 510f)
                lineTo(710f, 540f)
                lineTo(680f, 540f)
                lineTo(680f, 507f)
                quadTo(638f, 496f, 592.5f, 465f)
                quadTo(547f, 434f, 521f, 392f)
                quadTo(509f, 426f, 502.5f, 467f)
                quadTo(496f, 508f, 498f, 540f)
                lineTo(595f, 677f)
                lineTo(595f, 920f)
                lineTo(535f, 920f)
                lineTo(535f, 701f)
                lineTo(450f, 606f)
                lineTo(440f, 760f)
                lineTo(320f, 920f)
                close()
                moveTo(538f, 206f)
                quadTo(508f, 206f, 486.5f, 184.5f)
                quadTo(465f, 163f, 465f, 133f)
                quadTo(465f, 103f, 486.5f, 81.5f)
                quadTo(508f, 60f, 538f, 60f)
                quadTo(568f, 60f, 589.5f, 81.5f)
                quadTo(611f, 103f, 611f, 133f)
                quadTo(611f, 163f, 589.5f, 184.5f)
                quadTo(568f, 206f, 538f, 206f)
                close()
            }
        }.build()
        return _Elderly!!
    }

@Suppress("ObjectPropertyName")
private var _Elderly: ImageVector? = null
