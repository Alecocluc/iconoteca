package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AccessibleForward: ImageVector
    get() {
        if (_AccessibleForward != null) {
            return _AccessibleForward!!
        }
        _AccessibleForward = ImageVector.Builder(
            name = "AccessibleForward",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(313.19f, 880f)
                quadTo(234f, 880f, 177f, 823f)
                quadTo(120f, 766f, 120f, 687f)
                quadTo(120f, 608f, 177f, 551f)
                quadTo(234f, 494f, 313f, 494f)
                lineTo(313f, 554f)
                quadTo(259f, 554f, 219.5f, 593.5f)
                quadTo(180f, 633f, 180f, 687f)
                quadTo(180f, 741f, 219.5f, 780.5f)
                quadTo(259f, 820f, 313f, 820f)
                quadTo(367f, 820f, 405.5f, 782.5f)
                quadTo(444f, 745f, 444f, 676f)
                lineTo(504f, 676f)
                quadTo(504f, 769f, 448.19f, 824.5f)
                quadTo(392.37f, 880f, 313.19f, 880f)
                close()
                moveTo(687f, 840f)
                lineTo(687f, 646f)
                lineTo(430f, 646f)
                quadTo(381f, 646f, 356.5f, 608f)
                quadTo(332f, 570f, 352f, 527f)
                lineTo(438f, 338f)
                lineTo(344f, 338f)
                lineTo(317f, 411f)
                lineTo(257f, 391f)
                lineTo(285f, 316f)
                quadTo(292f, 299f, 304.5f, 288.5f)
                quadTo(317f, 278f, 339.14f, 278f)
                lineTo(531f, 278f)
                quadTo(571f, 278f, 593.5f, 310f)
                quadTo(616f, 342f, 600f, 376f)
                lineTo(510f, 567f)
                lineTo(672f, 567f)
                quadTo(702.94f, 567f, 724.97f, 589.03f)
                quadTo(747f, 611.06f, 747f, 642f)
                lineTo(747f, 840f)
                lineTo(687f, 840f)
                close()
                moveTo(580.5f, 224.58f)
                quadTo(559f, 203.16f, 559f, 173.08f)
                quadTo(559f, 143f, 580.42f, 121.5f)
                quadTo(601.84f, 100f, 631.92f, 100f)
                quadTo(662f, 100f, 683.5f, 121.42f)
                quadTo(705f, 142.84f, 705f, 172.92f)
                quadTo(705f, 203f, 683.58f, 224.5f)
                quadTo(662.16f, 246f, 632.08f, 246f)
                quadTo(602f, 246f, 580.5f, 224.58f)
                close()
            }
        }.build()
        return _AccessibleForward!!
    }

@Suppress("ObjectPropertyName")
private var _AccessibleForward: ImageVector? = null
