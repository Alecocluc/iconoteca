package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HeadsetOff: ImageVector
    get() {
        if (_HeadsetOff != null) {
            return _HeadsetOff!!
        }
        _HeadsetOff = ImageVector.Builder(
            name = "HeadsetOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(840f, 752f)
                lineTo(780f, 692f)
                lineTo(780f, 565f)
                lineTo(653f, 565f)
                lineTo(593f, 505f)
                lineTo(780f, 505f)
                lineTo(780f, 437f)
                quadTo(780f, 313f, 693f, 223.5f)
                quadTo(606f, 134f, 482f, 134f)
                quadTo(431f, 134f, 381.5f, 152f)
                quadTo(332f, 170f, 292f, 204f)
                lineTo(248f, 160f)
                quadTo(293f, 122f, 353f, 98f)
                quadTo(413f, 74f, 482f, 74f)
                quadTo(557f, 74f, 622.5f, 102.5f)
                quadTo(688f, 131f, 736f, 180.5f)
                quadTo(784f, 230f, 812f, 296f)
                quadTo(840f, 362f, 840f, 437f)
                lineTo(840f, 752f)
                close()
                moveTo(482f, 915f)
                lineTo(482f, 855f)
                lineTo(772f, 855f)
                lineTo(717f, 800f)
                lineTo(632f, 800f)
                lineTo(632f, 715f)
                lineTo(216f, 299f)
                quadTo(199f, 327f, 189.5f, 364f)
                quadTo(180f, 401f, 180f, 437f)
                lineTo(180f, 505f)
                lineTo(328f, 505f)
                lineTo(328f, 800f)
                lineTo(180f, 800f)
                quadTo(156f, 800f, 138f, 782f)
                quadTo(120f, 764f, 120f, 740f)
                lineTo(120f, 437f)
                quadTo(120f, 384f, 133.5f, 336.5f)
                quadTo(147f, 289f, 170f, 253f)
                lineTo(40f, 123f)
                lineTo(83f, 80f)
                lineTo(881f, 878f)
                lineTo(881f, 915f)
                lineTo(482f, 915f)
                close()
                moveTo(180f, 740f)
                lineTo(268f, 740f)
                lineTo(268f, 565f)
                lineTo(180f, 565f)
                lineTo(180f, 740f)
                close()
                moveTo(180f, 565f)
                lineTo(268f, 565f)
                lineTo(180f, 565f)
                close()
                moveTo(653f, 565f)
                lineTo(780f, 565f)
                lineTo(653f, 565f)
                close()
            }
        }.build()
        return _HeadsetOff!!
    }

@Suppress("ObjectPropertyName")
private var _HeadsetOff: ImageVector? = null
