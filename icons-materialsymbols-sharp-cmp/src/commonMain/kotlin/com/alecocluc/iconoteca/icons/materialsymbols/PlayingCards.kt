package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PlayingCards: ImageVector
    get() {
        if (_PlayingCards != null) {
            return _PlayingCards!!
        }
        _PlayingCards = ImageVector.Builder(
            name = "PlayingCards",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(604f, 571f)
                lineTo(644f, 426f)
                lineTo(520f, 341f)
                lineTo(480f, 486f)
                lineTo(604f, 571f)
                close()
                moveTo(195f, 800f)
                lineTo(56f, 743f)
                lineTo(195f, 413f)
                lineTo(195f, 800f)
                close()
                moveTo(255f, 858f)
                lineTo(255f, 463f)
                lineTo(402f, 858f)
                lineTo(255f, 858f)
                close()
                moveTo(464f, 854f)
                lineTo(231f, 219f)
                lineTo(663f, 63f)
                lineTo(898f, 696f)
                lineTo(464f, 854f)
                close()
                moveTo(500f, 776f)
                lineTo(818f, 660f)
                lineTo(627f, 141f)
                lineTo(309f, 256f)
                lineTo(500f, 776f)
                close()
                moveTo(564f, 458f)
                close()
            }
        }.build()
        return _PlayingCards!!
    }

@Suppress("ObjectPropertyName")
private var _PlayingCards: ImageVector? = null
