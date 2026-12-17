package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AccessibilityNew: ImageVector
    get() {
        if (_AccessibilityNew != null) {
            return _AccessibilityNew!!
        }
        _AccessibilityNew = ImageVector.Builder(
            name = "AccessibilityNew",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(428.5f, 204.5f)
                quadTo(407f, 183f, 407f, 153f)
                quadTo(407f, 123f, 428.5f, 101.5f)
                quadTo(450f, 80f, 480f, 80f)
                quadTo(510f, 80f, 531.5f, 101.5f)
                quadTo(553f, 123f, 553f, 153f)
                quadTo(553f, 183f, 531.5f, 204.5f)
                quadTo(510f, 226f, 480f, 226f)
                quadTo(450f, 226f, 428.5f, 204.5f)
                close()
                moveTo(373f, 850f)
                lineTo(373f, 347f)
                quadTo(315f, 342f, 259.5f, 335.5f)
                quadTo(204f, 329f, 153f, 318f)
                quadTo(139f, 315f, 132f, 304f)
                quadTo(125f, 293f, 128f, 280f)
                quadTo(131f, 267f, 143f, 261f)
                quadTo(155f, 255f, 169f, 258f)
                quadTo(245f, 274f, 321f, 280.5f)
                quadTo(397f, 287f, 480f, 287f)
                quadTo(563f, 287f, 639f, 280.5f)
                quadTo(715f, 274f, 791f, 258f)
                quadTo(805f, 255f, 817f, 261f)
                quadTo(829f, 267f, 832f, 280f)
                quadTo(835f, 293f, 828f, 304f)
                quadTo(821f, 315f, 807f, 318f)
                quadTo(756f, 329f, 700.5f, 335.5f)
                quadTo(645f, 342f, 587f, 347f)
                lineTo(587f, 850f)
                quadTo(587f, 863f, 578.5f, 871.5f)
                quadTo(570f, 880f, 557f, 880f)
                quadTo(544f, 880f, 535.5f, 871.5f)
                quadTo(527f, 863f, 527f, 850f)
                lineTo(527f, 620f)
                lineTo(433f, 620f)
                lineTo(433f, 850f)
                quadTo(433f, 863f, 424.5f, 871.5f)
                quadTo(416f, 880f, 403f, 880f)
                quadTo(390f, 880f, 381.5f, 871.5f)
                quadTo(373f, 863f, 373f, 850f)
                close()
            }
        }.build()
        return _AccessibilityNew!!
    }

@Suppress("ObjectPropertyName")
private var _AccessibilityNew: ImageVector? = null
