package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.EarbudLeft: ImageVector
    get() {
        if (_EarbudLeft != null) {
            return _EarbudLeft!!
        }
        _EarbudLeft = ImageVector.Builder(
            name = "EarbudLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(303f, 880f)
                quadTo(279f, 880f, 261f, 862f)
                quadTo(243f, 844f, 243f, 820f)
                lineTo(243f, 469f)
                lineTo(180f, 469f)
                quadTo(156f, 469f, 138f, 451f)
                quadTo(120f, 433f, 120f, 409f)
                lineTo(120f, 220f)
                quadTo(120f, 196f, 138f, 178f)
                quadTo(156f, 160f, 180f, 160f)
                lineTo(574f, 160f)
                lineTo(574f, 220f)
                lineTo(180f, 220f)
                lineTo(180f, 409f)
                lineTo(273f, 409f)
                quadTo(285.75f, 409f, 294.38f, 417.62f)
                quadTo(303f, 426.25f, 303f, 439f)
                lineTo(303f, 820f)
                lineTo(409f, 820f)
                lineTo(409f, 439f)
                quadTo(409f, 426.25f, 417.63f, 417.62f)
                quadTo(426.25f, 409f, 439f, 409f)
                lineTo(574f, 409f)
                lineTo(574f, 469f)
                lineTo(469f, 469f)
                lineTo(469f, 820f)
                quadTo(469f, 844f, 451f, 862f)
                quadTo(433f, 880f, 409f, 880f)
                lineTo(303f, 880f)
                close()
                moveTo(771.17f, 482f)
                quadTo(702.33f, 551f, 604f, 551f)
                quadTo(591.25f, 551f, 582.63f, 542.37f)
                quadTo(574f, 533.75f, 574f, 521f)
                lineTo(574f, 110f)
                quadTo(574f, 97.25f, 582.63f, 88.62f)
                quadTo(591.25f, 80f, 604f, 80f)
                quadTo(702.33f, 80f, 771.17f, 148.56f)
                quadTo(840f, 217.12f, 840f, 315.06f)
                quadTo(840f, 413f, 771.17f, 482f)
                close()
                moveTo(738.5f, 205f)
                quadTo(697f, 158f, 634f, 142f)
                lineTo(634f, 489f)
                quadTo(697f, 473f, 738.5f, 425.5f)
                quadTo(780f, 378f, 780f, 315f)
                quadTo(780f, 252f, 738.5f, 205f)
                close()
                moveTo(356f, 315f)
                close()
                moveTo(634f, 315f)
                close()
            }
        }.build()
        return _EarbudLeft!!
    }

@Suppress("ObjectPropertyName")
private var _EarbudLeft: ImageVector? = null
