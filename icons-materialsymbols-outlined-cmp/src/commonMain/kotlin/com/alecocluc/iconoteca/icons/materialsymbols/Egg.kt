package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Egg: ImageVector
    get() {
        if (_Egg != null) {
            return _Egg!!
        }
        _Egg = ImageVector.Builder(
            name = "Egg",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(281.5f, 758.5f)
                quadTo(200f, 677f, 200f, 560f)
                quadTo(200f, 483f, 225.5f, 405f)
                quadTo(251f, 327f, 291.5f, 263.5f)
                quadTo(332f, 200f, 382f, 160f)
                quadTo(432f, 120f, 480f, 120f)
                quadTo(529f, 120f, 578.5f, 160f)
                quadTo(628f, 200f, 668.5f, 263.5f)
                quadTo(709f, 327f, 734.5f, 405f)
                quadTo(760f, 483f, 760f, 560f)
                quadTo(760f, 677f, 678.5f, 758.5f)
                quadTo(597f, 840f, 480f, 840f)
                quadTo(363f, 840f, 281.5f, 758.5f)
                close()
                moveTo(650f, 729.8f)
                quadTo(720f, 659.6f, 720f, 560f)
                quadTo(720f, 494f, 697.5f, 423.5f)
                quadTo(675f, 353f, 639.33f, 294.66f)
                quadTo(603.65f, 236.33f, 561.33f, 198.16f)
                quadTo(519f, 160f, 480f, 160f)
                quadTo(441f, 160f, 398.5f, 197.5f)
                quadTo(356f, 235f, 320.5f, 293.5f)
                quadTo(285f, 352f, 262.5f, 423f)
                quadTo(240f, 494f, 240f, 560f)
                quadTo(240f, 659.6f, 310f, 729.8f)
                quadTo(380f, 800f, 480f, 800f)
                quadTo(580f, 800f, 650f, 729.8f)
                close()
                moveTo(505f, 719f)
                quadTo(513.5f, 719f, 519.25f, 713f)
                quadTo(525f, 707f, 525f, 699f)
                quadTo(525f, 691f, 519.25f, 685f)
                quadTo(513.5f, 679f, 505f, 679f)
                quadTo(446.67f, 679f, 405.83f, 638.17f)
                quadTo(365f, 597.33f, 365f, 539f)
                quadTo(365f, 530.5f, 359f, 524.75f)
                quadTo(353f, 519f, 345f, 519f)
                quadTo(337f, 519f, 331f, 524.75f)
                quadTo(325f, 530.5f, 325f, 539f)
                quadTo(325f, 613.7f, 377.65f, 666.35f)
                quadTo(430.3f, 719f, 505f, 719f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Egg!!
    }

@Suppress("ObjectPropertyName")
private var _Egg: ImageVector? = null
