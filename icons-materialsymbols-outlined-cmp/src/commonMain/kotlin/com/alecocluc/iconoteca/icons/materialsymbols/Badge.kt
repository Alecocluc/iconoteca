package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Badge: ImageVector
    get() {
        if (_Badge != null) {
            return _Badge!!
        }
        _Badge = ImageVector.Builder(
            name = "Badge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820f)
                lineTo(80f, 340f)
                quadTo(80f, 316f, 98f, 298f)
                quadTo(116f, 280f, 140f, 280f)
                lineTo(390f, 280f)
                lineTo(390f, 140f)
                quadTo(390f, 116f, 408f, 98f)
                quadTo(426f, 80f, 450f, 80f)
                lineTo(510f, 80f)
                quadTo(534f, 80f, 552f, 98f)
                quadTo(570f, 116f, 570f, 140f)
                lineTo(570f, 280f)
                lineTo(820f, 280f)
                quadTo(844f, 280f, 862f, 298f)
                quadTo(880f, 316f, 880f, 340f)
                lineTo(880f, 820f)
                quadTo(880f, 844f, 862f, 862f)
                quadTo(844f, 880f, 820f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(140f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 340f)
                lineTo(570f, 340f)
                lineTo(570f, 370f)
                quadTo(570f, 398f, 552f, 414f)
                quadTo(534f, 430f, 510f, 430f)
                lineTo(450f, 430f)
                quadTo(426f, 430f, 408f, 414f)
                quadTo(390f, 398f, 390f, 370f)
                lineTo(390f, 340f)
                lineTo(140f, 340f)
                lineTo(140f, 820f)
                close()
                moveTo(232f, 713f)
                lineTo(471f, 713f)
                lineTo(471f, 699f)
                quadTo(471f, 681f, 462f, 667f)
                quadTo(453f, 653f, 439f, 648f)
                quadTo(407f, 637f, 389f, 633.5f)
                quadTo(371f, 630f, 354f, 630f)
                quadTo(335f, 630f, 313.5f, 634.5f)
                quadTo(292f, 639f, 265f, 648f)
                quadTo(250f, 653f, 241f, 667f)
                quadTo(232f, 681f, 232f, 699f)
                lineTo(232f, 713f)
                close()
                moveTo(568f, 646f)
                lineTo(738f, 646f)
                lineTo(738f, 596f)
                lineTo(568f, 596f)
                lineTo(568f, 646f)
                close()
                moveTo(392.5f, 580.5f)
                quadTo(408f, 565f, 408f, 542f)
                quadTo(408f, 519f, 392.5f, 503.5f)
                quadTo(377f, 488f, 354f, 488f)
                quadTo(331f, 488f, 315.5f, 503.5f)
                quadTo(300f, 519f, 300f, 542f)
                quadTo(300f, 565f, 315.5f, 580.5f)
                quadTo(331f, 596f, 354f, 596f)
                quadTo(377f, 596f, 392.5f, 580.5f)
                close()
                moveTo(568f, 533f)
                lineTo(738f, 533f)
                lineTo(738f, 483f)
                lineTo(568f, 483f)
                lineTo(568f, 533f)
                close()
                moveTo(450f, 370f)
                lineTo(510f, 370f)
                lineTo(510f, 140f)
                lineTo(450f, 140f)
                lineTo(450f, 370f)
                close()
                moveTo(480f, 580f)
                close()
            }
        }.build()
        return _Badge!!
    }

@Suppress("ObjectPropertyName")
private var _Badge: ImageVector? = null
