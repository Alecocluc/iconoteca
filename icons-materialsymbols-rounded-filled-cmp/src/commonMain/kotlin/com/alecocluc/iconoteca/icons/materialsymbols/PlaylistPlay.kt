package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PlaylistPlay: ImageVector
    get() {
        if (_PlaylistPlay != null) {
            return _PlaylistPlay!!
        }
        _PlaylistPlay = ImageVector.Builder(
            name = "PlaylistPlay",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 630f)
                quadTo(137.25f, 630f, 128.63f, 621.32f)
                quadTo(120f, 612.65f, 120f, 599.82f)
                quadTo(120f, 587f, 128.63f, 578.5f)
                quadTo(137.25f, 570f, 150f, 570f)
                lineTo(396f, 570f)
                quadTo(408.75f, 570f, 417.38f, 578.68f)
                quadTo(426f, 587.35f, 426f, 600.18f)
                quadTo(426f, 613f, 417.38f, 621.5f)
                quadTo(408.75f, 630f, 396f, 630f)
                lineTo(150f, 630f)
                close()
                moveTo(150f, 465f)
                quadTo(137.25f, 465f, 128.63f, 456.32f)
                quadTo(120f, 447.65f, 120f, 434.82f)
                quadTo(120f, 422f, 128.63f, 413.5f)
                quadTo(137.25f, 405f, 150f, 405f)
                lineTo(563f, 405f)
                quadTo(575.75f, 405f, 584.38f, 413.68f)
                quadTo(593f, 422.35f, 593f, 435.18f)
                quadTo(593f, 448f, 584.38f, 456.5f)
                quadTo(575.75f, 465f, 563f, 465f)
                lineTo(150f, 465f)
                close()
                moveTo(150f, 300f)
                quadTo(137.25f, 300f, 128.63f, 291.32f)
                quadTo(120f, 282.65f, 120f, 269.82f)
                quadTo(120f, 257f, 128.63f, 248.5f)
                quadTo(137.25f, 240f, 150f, 240f)
                lineTo(563f, 240f)
                quadTo(575.75f, 240f, 584.38f, 248.68f)
                quadTo(593f, 257.35f, 593f, 270.18f)
                quadTo(593f, 283f, 584.38f, 291.5f)
                quadTo(575.75f, 300f, 563f, 300f)
                lineTo(150f, 300f)
                close()
                moveTo(686f, 822f)
                quadTo(682f, 825f, 678f, 825.5f)
                quadTo(674f, 826f, 670f, 824f)
                quadTo(666f, 822f, 664f, 818.4f)
                quadTo(662f, 814.8f, 662f, 810f)
                lineTo(662f, 548f)
                quadTo(662f, 543.2f, 664f, 539.6f)
                quadTo(666f, 536f, 670f, 534f)
                quadTo(674f, 532f, 678f, 532.5f)
                quadTo(682f, 533f, 686f, 536f)
                lineTo(864f, 667f)
                quadTo(867.33f, 669f, 868.67f, 672f)
                quadTo(870f, 675f, 870f, 679f)
                quadTo(870f, 683f, 868.67f, 686f)
                quadTo(867.33f, 689f, 864f, 691f)
                lineTo(686f, 822f)
                close()
            }
        }.build()
        return _PlaylistPlay!!
    }

@Suppress("ObjectPropertyName")
private var _PlaylistPlay: ImageVector? = null
