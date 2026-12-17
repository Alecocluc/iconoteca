package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HeadsetOff: ImageVector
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
                moveTo(840f, 680f)
                quadTo(840f, 709f, 818f, 708.5f)
                quadTo(796f, 708f, 780f, 692f)
                lineTo(644f, 556f)
                quadTo(630f, 542f, 637.5f, 523.5f)
                quadTo(645f, 505f, 665f, 505f)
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
                lineTo(840f, 680f)
                close()
                moveTo(512f, 915f)
                quadTo(499f, 915f, 490.5f, 906.5f)
                quadTo(482f, 898f, 482f, 885f)
                quadTo(482f, 872f, 490.5f, 863.5f)
                quadTo(499f, 855f, 512f, 855f)
                lineTo(772f, 855f)
                lineTo(717f, 800f)
                lineTo(692f, 800f)
                quadTo(667f, 800f, 649.5f, 782.5f)
                quadTo(632f, 765f, 632f, 740f)
                lineTo(632f, 715f)
                lineTo(216f, 299f)
                quadTo(199f, 327f, 189.5f, 364f)
                quadTo(180f, 401f, 180f, 437f)
                lineTo(180f, 505f)
                lineTo(268f, 505f)
                quadTo(293f, 505f, 310.5f, 522.5f)
                quadTo(328f, 540f, 328f, 565f)
                lineTo(328f, 740f)
                quadTo(328f, 765f, 310.5f, 782.5f)
                quadTo(293f, 800f, 268f, 800f)
                lineTo(180f, 800f)
                quadTo(156f, 800f, 138f, 782f)
                quadTo(120f, 764f, 120f, 740f)
                lineTo(120f, 437f)
                quadTo(120f, 384f, 133.5f, 336.5f)
                quadTo(147f, 289f, 170f, 253f)
                lineTo(61f, 144f)
                quadTo(52f, 135f, 52f, 123f)
                quadTo(52f, 111f, 61f, 102f)
                quadTo(70f, 93f, 82.5f, 93f)
                quadTo(95f, 93f, 104f, 102f)
                lineTo(880f, 877f)
                quadTo(891f, 888f, 885f, 901.5f)
                quadTo(879f, 915f, 864f, 915f)
                lineTo(512f, 915f)
                close()
            }
        }.build()
        return _HeadsetOff!!
    }

@Suppress("ObjectPropertyName")
private var _HeadsetOff: ImageVector? = null
