package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PhoneLocked: ImageVector
    get() {
        if (_PhoneLocked != null) {
            return _PhoneLocked!!
        }
        _PhoneLocked = ImageVector.Builder(
            name = "PhoneLocked",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(630f, 393f)
                quadTo(617f, 393f, 608.5f, 384.5f)
                quadTo(600f, 376f, 600f, 363f)
                lineTo(600f, 220f)
                quadTo(600f, 207f, 608.5f, 198.5f)
                quadTo(617f, 190f, 630f, 190f)
                lineTo(643f, 198f)
                lineTo(645f, 151f)
                quadTo(645f, 118f, 667f, 95f)
                quadTo(689f, 72f, 721f, 72f)
                quadTo(753f, 72f, 775f, 95f)
                quadTo(797f, 118f, 797f, 151f)
                lineTo(795f, 198f)
                lineTo(812f, 190f)
                quadTo(825f, 190f, 833.5f, 198.5f)
                quadTo(842f, 207f, 842f, 220f)
                lineTo(842f, 363f)
                quadTo(842f, 376f, 833.5f, 384.5f)
                quadTo(825f, 393f, 812f, 393f)
                lineTo(630f, 393f)
                close()
                moveTo(677f, 198f)
                lineTo(762f, 198f)
                lineTo(764f, 151f)
                quadTo(764f, 132f, 751.5f, 119f)
                quadTo(739f, 106f, 722f, 106f)
                quadTo(705f, 106f, 692f, 119f)
                quadTo(679f, 132f, 679f, 151f)
                lineTo(677f, 198f)
                close()
                moveTo(795f, 840f)
                quadTo(679f, 840f, 558.5f, 784f)
                quadTo(438f, 728f, 335f, 625f)
                quadTo(232f, 522f, 176f, 401.5f)
                quadTo(120f, 281f, 120f, 165f)
                quadTo(120f, 146f, 133f, 133f)
                quadTo(146f, 120f, 165f, 120f)
                lineTo(305f, 120f)
                quadTo(319f, 120f, 329f, 130f)
                quadTo(339f, 140f, 343f, 155f)
                lineTo(370f, 281f)
                quadTo(372f, 295f, 369.5f, 306.5f)
                quadTo(367f, 318f, 359f, 326f)
                lineTo(259f, 427f)
                quadTo(285f, 471f, 314f, 509f)
                quadTo(343f, 547f, 378f, 581f)
                quadTo(415f, 619f, 456f, 650.5f)
                quadTo(497f, 682f, 542f, 706f)
                lineTo(637f, 608f)
                quadTo(647f, 597f, 660f, 593f)
                quadTo(673f, 589f, 686f, 591f)
                lineTo(805f, 617f)
                quadTo(820f, 621f, 830f, 633f)
                quadTo(840f, 645f, 840f, 660f)
                lineTo(840f, 795f)
                quadTo(840f, 814f, 827f, 827f)
                quadTo(814f, 840f, 795f, 840f)
                close()
            }
        }.build()
        return _PhoneLocked!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneLocked: ImageVector? = null
