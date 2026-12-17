package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.CoffeeMaker: ImageVector
    get() {
        if (_CoffeeMaker != null) {
            return _CoffeeMaker!!
        }
        _CoffeeMaker = ImageVector.Builder(
            name = "CoffeeMaker",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 880f)
                lineTo(160f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 140f)
                lineTo(693f, 140f)
                lineTo(693f, 240f)
                lineTo(329f, 240f)
                lineTo(329f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(408f, 820f)
                quadTo(370f, 794f, 349.5f, 757f)
                quadTo(329f, 720f, 329f, 667f)
                lineTo(329f, 474f)
                lineTo(693f, 474f)
                lineTo(693f, 667f)
                quadTo(693f, 720f, 672f, 757f)
                quadTo(651f, 794f, 613f, 820f)
                lineTo(800f, 820f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(510.5f, 794f)
                quadTo(562f, 794f, 597.5f, 756.96f)
                quadTo(633f, 719.92f, 633f, 667f)
                lineTo(633f, 534f)
                lineTo(389f, 534f)
                lineTo(389f, 667f)
                quadTo(389f, 719.92f, 424f, 756.96f)
                quadTo(459f, 794f, 510.5f, 794f)
                close()
                moveTo(538f, 389f)
                quadTo(549f, 378f, 549f, 361f)
                quadTo(549f, 344f, 538f, 333f)
                quadTo(527f, 322f, 510f, 322f)
                quadTo(493f, 322f, 482f, 333f)
                quadTo(471f, 344f, 471f, 361f)
                quadTo(471f, 378f, 482f, 389f)
                quadTo(493f, 400f, 510f, 400f)
                quadTo(527f, 400f, 538f, 389f)
                close()
                moveTo(511f, 534f)
                close()
            }
        }.build()
        return _CoffeeMaker!!
    }

@Suppress("ObjectPropertyName")
private var _CoffeeMaker: ImageVector? = null
