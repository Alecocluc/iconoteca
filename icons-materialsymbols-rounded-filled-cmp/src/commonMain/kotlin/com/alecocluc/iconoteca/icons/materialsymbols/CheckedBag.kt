package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CheckedBag: ImageVector
    get() {
        if (_CheckedBag != null) {
            return _CheckedBag!!
        }
        _CheckedBag = ImageVector.Builder(
            name = "CheckedBag",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(319f, 720f)
                lineTo(319f, 240f)
                lineTo(357f, 240f)
                quadTo(357f, 186f, 393f, 153f)
                quadTo(429f, 120f, 479f, 120f)
                quadTo(529f, 120f, 565f, 153f)
                quadTo(601f, 186f, 601f, 240f)
                lineTo(639f, 240f)
                lineTo(639f, 720f)
                lineTo(319f, 720f)
                close()
                moveTo(401f, 240f)
                lineTo(557f, 240f)
                quadTo(557f, 206f, 533.5f, 185.5f)
                quadTo(510f, 165f, 479f, 165f)
                quadTo(448f, 165f, 424.5f, 185.5f)
                quadTo(401f, 206f, 401f, 240f)
                close()
                moveTo(684f, 720f)
                lineTo(684f, 240f)
                lineTo(740f, 240f)
                quadTo(764f, 240f, 782f, 258f)
                quadTo(800f, 276f, 800f, 300f)
                lineTo(800f, 660f)
                quadTo(800f, 684f, 782f, 702f)
                quadTo(764f, 720f, 740f, 720f)
                lineTo(684f, 720f)
                close()
                moveTo(218f, 720f)
                quadTo(194f, 720f, 176f, 702f)
                quadTo(158f, 684f, 158f, 660f)
                lineTo(158f, 300f)
                quadTo(158f, 276f, 176f, 258f)
                quadTo(194f, 240f, 218f, 240f)
                lineTo(274f, 240f)
                lineTo(274f, 720f)
                lineTo(218f, 720f)
                close()
                moveTo(110f, 840f)
                quadTo(97f, 840f, 88.5f, 831.5f)
                quadTo(80f, 823f, 80f, 810f)
                quadTo(80f, 797f, 88.5f, 788.5f)
                quadTo(97f, 780f, 110f, 780f)
                lineTo(850f, 780f)
                quadTo(863f, 780f, 871.5f, 788.5f)
                quadTo(880f, 797f, 880f, 810f)
                quadTo(880f, 823f, 871.5f, 831.5f)
                quadTo(863f, 840f, 850f, 840f)
                lineTo(110f, 840f)
                close()
            }
        }.build()
        return _CheckedBag!!
    }

@Suppress("ObjectPropertyName")
private var _CheckedBag: ImageVector? = null
