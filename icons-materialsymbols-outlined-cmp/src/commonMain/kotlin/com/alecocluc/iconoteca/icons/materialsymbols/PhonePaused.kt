package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PhonePaused: ImageVector
    get() {
        if (_PhonePaused != null) {
            return _PhonePaused!!
        }
        _PhonePaused = ImageVector.Builder(
            name = "PhonePaused",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(640f, 395f)
                lineTo(640f, 120f)
                lineTo(700f, 120f)
                lineTo(700f, 395f)
                lineTo(640f, 395f)
                close()
                moveTo(780f, 395f)
                lineTo(780f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 395f)
                lineTo(780f, 395f)
                close()
                moveTo(795f, 840f)
                quadTo(673f, 840f, 552.5f, 780f)
                quadTo(432f, 720f, 336f, 624f)
                quadTo(240f, 528f, 180f, 407.5f)
                quadTo(120f, 287f, 120f, 165f)
                quadTo(120f, 145.71f, 132.86f, 132.86f)
                quadTo(145.71f, 120f, 165f, 120f)
                lineTo(305f, 120f)
                quadTo(318.61f, 120f, 329.31f, 129.5f)
                quadTo(340f, 139f, 343f, 155f)
                lineTo(370f, 281f)
                quadTo(372f, 295f, 369.5f, 306.5f)
                quadTo(367f, 318f, 359f, 326f)
                lineTo(259f, 427f)
                quadTo(315f, 520f, 384.5f, 589f)
                quadTo(454f, 658f, 542f, 706f)
                lineTo(637f, 608f)
                quadTo(647f, 597f, 660f, 592.5f)
                quadTo(673f, 588f, 686f, 591f)
                lineTo(805f, 617f)
                quadTo(820.31f, 620.37f, 830.16f, 632.19f)
                quadTo(840f, 644f, 840f, 660f)
                lineTo(840f, 795f)
                quadTo(840f, 814.29f, 827.14f, 827.14f)
                quadTo(814.29f, 840f, 795f, 840f)
                close()
                moveTo(229f, 372f)
                lineTo(310f, 290f)
                lineTo(287f, 180f)
                lineTo(180f, 180f)
                quadTo(180f, 219f, 192f, 265.5f)
                quadTo(204f, 312f, 229f, 372f)
                close()
                moveTo(598f, 735f)
                quadTo(639f, 754f, 687f, 766f)
                quadTo(735f, 778f, 780f, 780f)
                lineTo(780f, 673f)
                lineTo(677f, 652f)
                lineTo(598f, 735f)
                close()
                moveTo(229f, 372f)
                close()
                moveTo(598f, 735f)
                close()
            }
        }.build()
        return _PhonePaused!!
    }

@Suppress("ObjectPropertyName")
private var _PhonePaused: ImageVector? = null
