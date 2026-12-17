package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Visibility: ImageVector
    get() {
        if (_Visibility != null) {
            return _Visibility!!
        }
        _Visibility = ImageVector.Builder(
            name = "Visibility",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(600.5f, 580.38f)
                quadTo(650f, 530.76f, 650f, 459.88f)
                quadTo(650f, 389f, 600.38f, 339.5f)
                quadTo(550.76f, 290f, 479.88f, 290f)
                quadTo(409f, 290f, 359.5f, 339.62f)
                quadTo(310f, 389.24f, 310f, 460.12f)
                quadTo(310f, 531f, 359.62f, 580.5f)
                quadTo(409.24f, 630f, 480.12f, 630f)
                quadTo(551f, 630f, 600.5f, 580.38f)
                close()
                moveTo(400.5f, 539.26f)
                quadTo(368f, 506.53f, 368f, 459.76f)
                quadTo(368f, 413f, 400.74f, 380.5f)
                quadTo(433.47f, 348f, 480.24f, 348f)
                quadTo(527f, 348f, 559.5f, 380.74f)
                quadTo(592f, 413.47f, 592f, 460.24f)
                quadTo(592f, 507f, 559.26f, 539.5f)
                quadTo(526.53f, 572f, 479.76f, 572f)
                quadTo(433f, 572f, 400.5f, 539.26f)
                close()
                moveTo(234.5f, 684f)
                quadTo(124f, 608f, 57f, 490f)
                quadTo(53f, 482.87f, 51f, 475.35f)
                quadTo(49f, 467.83f, 49f, 459.92f)
                quadTo(49f, 452f, 51f, 444.54f)
                quadTo(53f, 437.07f, 57f, 430f)
                quadTo(124f, 312f, 234.5f, 236f)
                quadTo(345f, 160f, 480f, 160f)
                quadTo(615f, 160f, 725.5f, 236f)
                quadTo(836f, 312f, 903f, 430f)
                quadTo(907f, 437.12f, 909f, 444.65f)
                quadTo(911f, 452.17f, 911f, 460.08f)
                quadTo(911f, 468f, 909f, 475.46f)
                quadTo(907f, 482.93f, 903f, 490f)
                quadTo(836f, 608f, 725.5f, 684f)
                quadTo(615f, 760f, 480f, 760f)
                quadTo(345f, 760f, 234.5f, 684f)
                close()
                moveTo(480f, 460f)
                close()
                moveTo(702.5f, 634.5f)
                quadTo(804f, 569f, 857f, 460f)
                quadTo(804f, 351f, 702.67f, 285.5f)
                quadTo(601.34f, 220f, 480.17f, 220f)
                quadTo(359f, 220f, 257.5f, 285.5f)
                quadTo(156f, 351f, 102f, 460f)
                quadTo(156f, 569f, 257.33f, 634.5f)
                quadTo(358.66f, 700f, 479.83f, 700f)
                quadTo(601f, 700f, 702.5f, 634.5f)
                close()
            }
        }.build()
        return _Visibility!!
    }

@Suppress("ObjectPropertyName")
private var _Visibility: ImageVector? = null
