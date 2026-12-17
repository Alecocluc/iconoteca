package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Snail: ImageVector
    get() {
        if (_Snail != null) {
            return _Snail!!
        }
        _Snail = ImageVector.Builder(
            name = "Snail",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 800f)
                quadTo(120f, 749f, 147.5f, 700.5f)
                quadTo(175f, 652f, 226f, 613f)
                quadTo(176f, 583f, 148f, 534f)
                quadTo(120f, 485f, 120f, 429f)
                quadTo(120f, 317f, 200.5f, 238.5f)
                quadTo(281f, 160f, 397f, 160f)
                quadTo(466f, 160f, 523.5f, 191.5f)
                quadTo(581f, 223f, 629f, 287f)
                quadTo(650f, 246f, 685.5f, 224f)
                quadTo(721f, 202f, 766f, 202f)
                quadTo(832f, 202f, 876f, 235f)
                quadTo(920f, 268f, 920f, 317f)
                quadTo(920f, 361f, 889.5f, 391.5f)
                quadTo(859f, 422f, 816f, 422f)
                lineTo(800f, 422f)
                lineTo(800f, 605f)
                quadTo(800f, 686f, 742f, 743f)
                quadTo(684f, 800f, 602f, 800f)
                lineTo(120f, 800f)
                close()
                moveTo(314f, 575f)
                quadTo(369f, 575f, 409f, 540f)
                quadTo(449f, 505f, 449f, 455f)
                quadTo(449f, 425f, 433f, 405.5f)
                quadTo(417f, 386f, 393f, 386f)
                quadTo(373f, 386f, 358.5f, 398f)
                quadTo(344f, 410f, 344f, 427f)
                lineTo(284f, 427f)
                quadTo(284f, 385f, 316f, 355.5f)
                quadTo(348f, 326f, 393f, 326f)
                quadTo(442f, 326f, 475.5f, 362f)
                quadTo(509f, 398f, 509f, 451f)
                quadTo(509f, 481f, 496f, 513.5f)
                quadTo(483f, 546f, 460f, 575f)
                lineTo(541f, 575f)
                quadTo(570f, 575f, 591.5f, 553.5f)
                quadTo(613f, 532f, 613f, 501f)
                lineTo(613f, 439f)
                quadTo(613f, 348f, 550f, 284f)
                quadTo(487f, 220f, 397f, 220f)
                quadTo(306f, 220f, 243f, 281f)
                quadTo(180f, 342f, 180f, 429f)
                quadTo(180f, 490f, 218.5f, 532.5f)
                quadTo(257f, 575f, 314f, 575f)
                close()
            }
        }.build()
        return _Snail!!
    }

@Suppress("ObjectPropertyName")
private var _Snail: ImageVector? = null
