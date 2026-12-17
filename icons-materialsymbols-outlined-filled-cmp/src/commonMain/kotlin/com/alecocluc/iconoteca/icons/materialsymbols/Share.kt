package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Share: ImageVector
    get() {
        if (_Share != null) {
            return _Share!!
        }
        _Share = ImageVector.Builder(
            name = "Share",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(686f, 880f)
                quadTo(638.5f, 880f, 605.25f, 846.75f)
                quadTo(572f, 813.5f, 572f, 766f)
                quadTo(572f, 758f, 577f, 732f)
                lineTo(278f, 557f)
                quadTo(261.72f, 574.34f, 240.36f, 584.17f)
                quadTo(219f, 594f, 194f, 594f)
                quadTo(146.5f, 594f, 113.25f, 561f)
                quadTo(80f, 528f, 80f, 480f)
                quadTo(80f, 432f, 113.25f, 399f)
                quadTo(146.5f, 366f, 194f, 366f)
                quadTo(218f, 366f, 239f, 375.3f)
                quadTo(260f, 384.59f, 276f, 401f)
                lineTo(577f, 228f)
                quadTo(575f, 220f, 573.5f, 211.5f)
                quadTo(572f, 203f, 572f, 194f)
                quadTo(572f, 146.5f, 605.25f, 113.25f)
                quadTo(638.5f, 80f, 686f, 80f)
                quadTo(733.5f, 80f, 766.75f, 113.25f)
                quadTo(800f, 146.5f, 800f, 194f)
                quadTo(800f, 241.5f, 766.75f, 274.75f)
                quadTo(733.5f, 308f, 686f, 308f)
                quadTo(662.73f, 308f, 642.36f, 299f)
                quadTo(622f, 290f, 606f, 275f)
                lineTo(302f, 444f)
                quadTo(305f, 452f, 306.5f, 461.5f)
                quadTo(308f, 471f, 308f, 479.5f)
                quadTo(308f, 488f, 307f, 495.5f)
                quadTo(306f, 503f, 304f, 511f)
                lineTo(607f, 684f)
                quadTo(623f, 669f, 643.09f, 660.5f)
                quadTo(663.19f, 652f, 686.16f, 652f)
                quadTo(734f, 652f, 767f, 685.25f)
                quadTo(800f, 718.5f, 800f, 766f)
                quadTo(800f, 813.5f, 766.75f, 846.75f)
                quadTo(733.5f, 880f, 686f, 880f)
                close()
            }
        }.build()
        return _Share!!
    }

@Suppress("ObjectPropertyName")
private var _Share: ImageVector? = null
