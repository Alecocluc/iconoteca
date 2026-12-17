package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Inventory2: ImageVector
    get() {
        if (_Inventory2 != null) {
            return _Inventory2!!
        }
        _Inventory2 = ImageVector.Builder(
            name = "Inventory2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 880f)
                quadTo(155.25f, 880f, 137.63f, 862.37f)
                quadTo(120f, 844.75f, 120f, 820f)
                lineTo(120f, 337f)
                quadTo(103f, 331f, 91.5f, 315.61f)
                quadTo(80f, 300.22f, 80f, 280f)
                lineTo(80f, 140f)
                quadTo(80f, 115.25f, 97.63f, 97.62f)
                quadTo(115.25f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(844.75f, 80f, 862.38f, 97.62f)
                quadTo(880f, 115.25f, 880f, 140f)
                lineTo(880f, 280f)
                quadTo(880f, 300.22f, 868.5f, 315.61f)
                quadTo(857f, 331f, 840f, 337f)
                lineTo(840f, 820f)
                quadTo(840f, 844.75f, 822.38f, 862.37f)
                quadTo(804.75f, 880f, 780f, 880f)
                lineTo(180f, 880f)
                close()
                moveTo(180f, 340f)
                lineTo(180f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 340f)
                lineTo(180f, 340f)
                close()
                moveTo(140f, 280f)
                lineTo(820f, 280f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 280f)
                close()
                moveTo(390f, 540f)
                lineTo(570f, 540f)
                quadTo(582.75f, 540f, 591.38f, 531.32f)
                quadTo(600f, 522.65f, 600f, 509.82f)
                quadTo(600f, 497f, 591.38f, 488.5f)
                quadTo(582.75f, 480f, 570f, 480f)
                lineTo(390f, 480f)
                quadTo(377.25f, 480f, 368.63f, 488.68f)
                quadTo(360f, 497.35f, 360f, 510.18f)
                quadTo(360f, 523f, 368.63f, 531.5f)
                quadTo(377.25f, 540f, 390f, 540f)
                close()
                moveTo(480f, 580f)
                close()
            }
        }.build()
        return _Inventory2!!
    }

@Suppress("ObjectPropertyName")
private var _Inventory2: ImageVector? = null
