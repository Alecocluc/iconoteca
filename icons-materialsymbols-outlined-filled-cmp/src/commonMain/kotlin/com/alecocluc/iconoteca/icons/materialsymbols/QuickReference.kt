package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.QuickReference: ImageVector
    get() {
        if (_QuickReference != null) {
            return _QuickReference!!
        }
        _QuickReference = ImageVector.Builder(
            name = "QuickReference",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(635f, 810f)
                lineTo(675f, 810f)
                lineTo(675f, 660f)
                lineTo(635f, 660f)
                lineTo(635f, 810f)
                close()
                moveTo(655f, 621f)
                quadTo(663f, 621f, 669f, 614.85f)
                quadTo(675f, 608.7f, 675f, 600.5f)
                quadTo(675f, 592.3f, 669f, 586.15f)
                quadTo(663f, 580f, 655f, 580f)
                quadTo(646f, 580f, 640.5f, 586f)
                quadTo(635f, 592f, 635f, 600.29f)
                quadTo(635f, 608.57f, 640.5f, 614.79f)
                quadTo(646f, 621f, 655f, 621f)
                close()
                moveTo(517.5f, 822.5f)
                quadTo(461f, 766f, 461f, 685f)
                quadTo(461f, 604f, 517.5f, 547.5f)
                quadTo(574f, 491f, 655f, 491f)
                quadTo(736f, 491f, 792.5f, 547.5f)
                quadTo(849f, 604f, 849f, 685f)
                quadTo(849f, 766f, 792.5f, 822.5f)
                quadTo(736f, 879f, 655f, 879f)
                quadTo(574f, 879f, 517.5f, 822.5f)
                close()
                moveTo(511f, 326f)
                lineTo(700f, 326f)
                lineTo(511f, 140f)
                lineTo(700f, 326f)
                lineTo(511f, 140f)
                lineTo(511f, 326f)
                close()
                moveTo(180f, 880f)
                quadTo(155.25f, 880f, 137.63f, 862.37f)
                quadTo(120f, 844.75f, 120f, 820f)
                lineTo(120f, 140f)
                quadTo(120f, 115.25f, 137.63f, 97.62f)
                quadTo(155.25f, 80f, 180f, 80f)
                lineTo(541f, 80f)
                lineTo(760f, 299f)
                lineTo(760f, 454f)
                quadTo(735f, 443f, 708.33f, 437f)
                quadTo(681.67f, 431f, 655f, 431f)
                quadTo(613f, 431f, 575f, 444f)
                quadTo(537f, 457f, 505f, 480f)
                lineTo(279f, 480f)
                lineTo(279f, 540f)
                lineTo(446f, 540f)
                quadTo(429f, 564f, 418.6f, 592.2f)
                quadTo(408.2f, 620.39f, 403f, 650f)
                lineTo(279f, 650f)
                lineTo(279f, 710f)
                lineTo(402f, 710f)
                quadTo(407f, 760f, 430.5f, 804f)
                quadTo(454f, 848f, 492f, 880f)
                lineTo(180f, 880f)
                close()
            }
        }.build()
        return _QuickReference!!
    }

@Suppress("ObjectPropertyName")
private var _QuickReference: ImageVector? = null
