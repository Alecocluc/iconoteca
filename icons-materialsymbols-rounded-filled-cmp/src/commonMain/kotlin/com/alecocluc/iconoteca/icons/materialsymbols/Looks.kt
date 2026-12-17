package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Looks: ImageVector
    get() {
        if (_Looks != null) {
            return _Looks!!
        }
        _Looks = ImageVector.Builder(
            name = "Looks",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 300f)
                quadTo(330f, 300f, 221.5f, 401f)
                quadTo(113f, 502f, 101f, 649f)
                quadTo(100f, 662f, 91.5f, 671f)
                quadTo(83f, 680f, 70f, 680f)
                quadTo(58f, 680f, 49f, 671.5f)
                quadTo(40f, 663f, 41f, 651f)
                quadTo(47f, 565f, 83.5f, 490f)
                quadTo(120f, 415f, 179f, 359.5f)
                quadTo(238f, 304f, 315.5f, 272f)
                quadTo(393f, 240f, 480f, 240f)
                quadTo(567f, 240f, 644.5f, 272f)
                quadTo(722f, 304f, 781f, 359.5f)
                quadTo(840f, 415f, 876.5f, 490f)
                quadTo(913f, 565f, 919f, 651f)
                quadTo(920f, 663f, 911f, 671.5f)
                quadTo(902f, 680f, 890f, 680f)
                quadTo(877f, 680f, 868.5f, 671f)
                quadTo(860f, 662f, 859f, 649f)
                quadTo(847f, 502f, 739f, 401f)
                quadTo(631f, 300f, 480f, 300f)
                close()
                moveTo(480f, 420f)
                quadTo(378f, 420f, 304.5f, 487f)
                quadTo(231f, 554f, 221f, 654f)
                quadTo(220f, 665f, 211f, 672.5f)
                quadTo(202f, 680f, 190f, 680f)
                quadTo(177f, 680f, 168.5f, 670.5f)
                quadTo(160f, 661f, 162f, 648f)
                quadTo(174f, 525f, 264f, 442.5f)
                quadTo(354f, 360f, 480f, 360f)
                quadTo(606f, 360f, 696f, 442.5f)
                quadTo(786f, 525f, 798f, 648f)
                quadTo(800f, 661f, 791.5f, 670.5f)
                quadTo(783f, 680f, 770f, 680f)
                quadTo(758f, 680f, 749f, 672.5f)
                quadTo(740f, 665f, 739f, 654f)
                quadTo(729f, 554f, 655.5f, 487f)
                quadTo(582f, 420f, 480f, 420f)
                close()
            }
        }.build()
        return _Looks!!
    }

@Suppress("ObjectPropertyName")
private var _Looks: ImageVector? = null
