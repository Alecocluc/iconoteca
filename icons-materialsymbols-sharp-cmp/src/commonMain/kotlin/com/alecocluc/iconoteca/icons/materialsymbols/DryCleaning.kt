package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DryCleaning: ImageVector
    get() {
        if (_DryCleaning != null) {
            return _DryCleaning!!
        }
        _DryCleaning = ImageVector.Builder(
            name = "DryCleaning",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 880f)
                lineTo(280f, 631f)
                lineTo(120f, 631f)
                lineTo(120f, 483f)
                lineTo(453f, 341f)
                lineTo(453f, 299f)
                quadTo(416f, 289f, 392.5f, 258.5f)
                quadTo(369f, 228f, 369f, 190f)
                quadTo(369f, 144.17f, 402f, 112.08f)
                quadTo(435f, 80f, 481f, 80f)
                quadTo(527f, 80f, 560f, 112.08f)
                quadTo(593f, 144.17f, 593f, 190f)
                lineTo(533f, 190f)
                quadTo(533f, 169f, 517.5f, 154.5f)
                quadTo(502f, 140f, 481f, 140f)
                quadTo(460f, 140f, 444.5f, 154.37f)
                quadTo(429f, 168.75f, 429f, 190f)
                quadTo(429f, 212.95f, 444.52f, 228.47f)
                quadTo(460.05f, 244f, 483f, 244f)
                lineTo(513f, 244f)
                lineTo(513f, 341f)
                lineTo(840f, 484f)
                lineTo(840f, 631f)
                lineTo(680f, 631f)
                lineTo(680f, 880f)
                lineTo(280f, 880f)
                close()
                moveTo(180f, 571f)
                lineTo(280f, 571f)
                lineTo(280f, 520f)
                lineTo(680f, 520f)
                lineTo(680f, 571f)
                lineTo(780f, 571f)
                lineTo(780f, 526f)
                lineTo(483f, 392f)
                lineTo(180f, 526f)
                lineTo(180f, 571f)
                close()
                moveTo(340f, 820f)
                lineTo(620f, 820f)
                lineTo(620f, 580f)
                lineTo(340f, 580f)
                lineTo(340f, 820f)
                close()
                moveTo(340f, 580f)
                lineTo(620f, 580f)
                lineTo(340f, 580f)
                close()
            }
        }.build()
        return _DryCleaning!!
    }

@Suppress("ObjectPropertyName")
private var _DryCleaning: ImageVector? = null
