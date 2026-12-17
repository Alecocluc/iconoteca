package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.IdentityPlatform: ImageVector
    get() {
        if (_IdentityPlatform != null) {
            return _IdentityPlatform!!
        }
        _IdentityPlatform = ImageVector.Builder(
            name = "IdentityPlatform",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(449f, 810f)
                quadTo(463f, 819f, 480f, 818.5f)
                quadTo(497f, 818f, 511f, 810f)
                lineTo(704f, 694f)
                quadTo(656f, 655f, 599f, 632.5f)
                quadTo(542f, 610f, 480f, 610f)
                quadTo(418f, 610f, 361f, 632.5f)
                quadTo(304f, 655f, 255f, 693f)
                lineTo(449f, 810f)
                close()
                moveTo(572f, 472f)
                quadTo(610f, 434f, 610f, 380f)
                quadTo(610f, 326f, 572f, 288f)
                quadTo(534f, 250f, 480f, 250f)
                quadTo(426f, 250f, 388f, 288f)
                quadTo(350f, 326f, 350f, 380f)
                quadTo(350f, 434f, 388f, 472f)
                quadTo(426f, 510f, 480f, 510f)
                quadTo(534f, 510f, 572f, 472f)
                close()
                moveTo(449f, 881f)
                lineTo(149f, 698f)
                quadTo(135f, 690f, 127.5f, 676f)
                quadTo(120f, 662f, 120f, 646f)
                lineTo(120f, 314f)
                quadTo(120f, 298f, 127.5f, 284f)
                quadTo(135f, 270f, 149f, 262f)
                lineTo(449f, 79f)
                quadTo(463f, 70f, 480f, 70f)
                quadTo(497f, 70f, 511f, 79f)
                lineTo(811f, 262f)
                quadTo(825f, 270f, 832.5f, 284f)
                quadTo(840f, 298f, 840f, 314f)
                lineTo(840f, 646f)
                quadTo(840f, 662f, 832.5f, 676f)
                quadTo(825f, 690f, 811f, 698f)
                lineTo(511f, 881f)
                quadTo(497f, 890f, 480f, 890f)
                quadTo(463f, 890f, 449f, 881f)
                close()
            }
        }.build()
        return _IdentityPlatform!!
    }

@Suppress("ObjectPropertyName")
private var _IdentityPlatform: ImageVector? = null
