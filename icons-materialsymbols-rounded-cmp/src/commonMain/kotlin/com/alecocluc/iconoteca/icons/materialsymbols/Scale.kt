package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Scale: ImageVector
    get() {
        if (_Scale != null) {
            return _Scale!!
        }
        _Scale = ImageVector.Builder(
            name = "Scale",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(290f, 880f)
                lineTo(112f, 880f)
                quadTo(99f, 880f, 90f, 870.5f)
                quadTo(81f, 861f, 82f, 848f)
                quadTo(92f, 698f, 172.5f, 585f)
                quadTo(253f, 472f, 410f, 449f)
                lineTo(410f, 310f)
                quadTo(368f, 305f, 317f, 292f)
                quadTo(266f, 279f, 219.5f, 255.5f)
                quadTo(173f, 232f, 137.5f, 198f)
                quadTo(102f, 164f, 90f, 117f)
                quadTo(86f, 103f, 95f, 91.5f)
                quadTo(104f, 80f, 119f, 80f)
                lineTo(841f, 80f)
                quadTo(856f, 80f, 865f, 91.5f)
                quadTo(874f, 103f, 870f, 117f)
                quadTo(858f, 164f, 822.5f, 198f)
                quadTo(787f, 232f, 740.5f, 255.5f)
                quadTo(694f, 279f, 643f, 292f)
                quadTo(592f, 305f, 550f, 310f)
                lineTo(550f, 449f)
                quadTo(707f, 472f, 787.5f, 585f)
                quadTo(868f, 698f, 878f, 848f)
                quadTo(879f, 861f, 870f, 870.5f)
                quadTo(861f, 880f, 848f, 880f)
                lineTo(670f, 880f)
                quadTo(657f, 880f, 648.5f, 871.5f)
                quadTo(640f, 863f, 640f, 850f)
                quadTo(640f, 837f, 648.5f, 828.5f)
                quadTo(657f, 820f, 670f, 820f)
                lineTo(817f, 820f)
                quadTo(799f, 668f, 706f, 585.5f)
                quadTo(613f, 503f, 480f, 503f)
                quadTo(347f, 503f, 254f, 585.5f)
                quadTo(161f, 668f, 143f, 820f)
                lineTo(290f, 820f)
                quadTo(303f, 820f, 311.5f, 828.5f)
                quadTo(320f, 837f, 320f, 850f)
                quadTo(320f, 863f, 311.5f, 871.5f)
                quadTo(303f, 880f, 290f, 880f)
                close()
                moveTo(676f, 218.5f)
                quadTo(766f, 182f, 795f, 140f)
                lineTo(165f, 140f)
                quadTo(194f, 182f, 284f, 218.5f)
                quadTo(374f, 255f, 480f, 255f)
                quadTo(586f, 255f, 676f, 218.5f)
                close()
                moveTo(480f, 880f)
                quadTo(447f, 880f, 423.5f, 856.5f)
                quadTo(400f, 833f, 400f, 800f)
                quadTo(400f, 783f, 406.5f, 769f)
                quadTo(413f, 755f, 424f, 744f)
                quadTo(436f, 732f, 457f, 719.5f)
                quadTo(478f, 707f, 507f, 694f)
                lineTo(607f, 653f)
                quadTo(616f, 649f, 623f, 656.5f)
                quadTo(630f, 664f, 626f, 673f)
                lineTo(585f, 773f)
                quadTo(572f, 802f, 560f, 823f)
                quadTo(548f, 844f, 536f, 856f)
                quadTo(525f, 867f, 511f, 873.5f)
                quadTo(497f, 880f, 480f, 880f)
                close()
                moveTo(480f, 255f)
                close()
            }
        }.build()
        return _Scale!!
    }

@Suppress("ObjectPropertyName")
private var _Scale: ImageVector? = null
