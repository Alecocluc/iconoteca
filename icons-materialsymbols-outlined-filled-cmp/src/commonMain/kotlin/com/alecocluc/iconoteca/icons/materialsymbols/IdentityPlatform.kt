package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.IdentityPlatform: ImageVector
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
                moveTo(480f, 829f)
                lineTo(704f, 694f)
                quadTo(656f, 655f, 599f, 632.5f)
                quadTo(542f, 610f, 480f, 610f)
                quadTo(418f, 610f, 361f, 632.5f)
                quadTo(304f, 655f, 255f, 693f)
                lineTo(480f, 829f)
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
                moveTo(480f, 900f)
                lineTo(120f, 680f)
                lineTo(120f, 280f)
                lineTo(480f, 60f)
                lineTo(840f, 280f)
                lineTo(840f, 680f)
                lineTo(480f, 900f)
                close()
            }
        }.build()
        return _IdentityPlatform!!
    }

@Suppress("ObjectPropertyName")
private var _IdentityPlatform: ImageVector? = null
