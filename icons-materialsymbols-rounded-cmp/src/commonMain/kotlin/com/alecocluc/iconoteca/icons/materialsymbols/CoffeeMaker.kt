package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.CoffeeMaker: ImageVector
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
                moveTo(220f, 880f)
                quadTo(197f, 880f, 178.5f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 117f, 178.5f, 98.5f)
                quadTo(197f, 80f, 220f, 80f)
                lineTo(770f, 80f)
                quadTo(782.75f, 80f, 791.38f, 88.68f)
                quadTo(800f, 97.35f, 800f, 110.18f)
                quadTo(800f, 123f, 791.38f, 131.5f)
                quadTo(782.75f, 140f, 770f, 140f)
                lineTo(693f, 140f)
                lineTo(693f, 200f)
                quadTo(693f, 214f, 680.5f, 227f)
                quadTo(668f, 240f, 654f, 240f)
                lineTo(368f, 240f)
                quadTo(354f, 240f, 341.5f, 227f)
                quadTo(329f, 214f, 329f, 200f)
                lineTo(329f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(408f, 820f)
                quadTo(370f, 794f, 349.5f, 757f)
                quadTo(329f, 720f, 329f, 667f)
                lineTo(329f, 534f)
                quadTo(329f, 509.25f, 346.63f, 491.62f)
                quadTo(364.25f, 474f, 389f, 474f)
                lineTo(633f, 474f)
                quadTo(657.75f, 474f, 675.38f, 491.62f)
                quadTo(693f, 509.25f, 693f, 534f)
                lineTo(693f, 667f)
                quadTo(693f, 720f, 672f, 757f)
                quadTo(651f, 794f, 613f, 820f)
                lineTo(770f, 820f)
                quadTo(782.75f, 820f, 791.38f, 828.68f)
                quadTo(800f, 837.35f, 800f, 850.18f)
                quadTo(800f, 863f, 791.38f, 871.5f)
                quadTo(782.75f, 880f, 770f, 880f)
                lineTo(220f, 880f)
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
