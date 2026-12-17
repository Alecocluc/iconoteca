package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PlayingCards: ImageVector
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
                moveTo(610f, 551f)
                lineTo(639f, 446f)
                quadTo(641f, 437f, 638f, 428f)
                quadTo(635f, 419f, 627f, 414f)
                lineTo(537f, 352f)
                quadTo(531f, 347f, 523.66f, 349.88f)
                quadTo(516.32f, 352.76f, 514f, 361f)
                lineTo(485f, 466f)
                quadTo(483f, 475f, 486f, 484f)
                quadTo(489f, 493f, 497f, 498f)
                lineTo(587f, 560f)
                quadTo(593f, 565f, 600.34f, 562.12f)
                quadTo(607.68f, 559.24f, 610f, 551f)
                close()
                moveTo(195f, 800f)
                lineTo(129f, 773f)
                quadTo(96.83f, 758.97f, 85.42f, 724.99f)
                quadTo(74f, 691f, 92f, 658f)
                lineTo(195f, 413f)
                lineTo(195f, 800f)
                close()
                moveTo(337f, 858f)
                quadTo(303.17f, 858f, 279.09f, 834f)
                quadTo(255f, 810f, 255f, 776f)
                lineTo(255f, 463f)
                lineTo(392f, 831f)
                quadTo(395f, 839f, 398.5f, 845f)
                quadTo(402f, 851f, 408f, 858f)
                lineTo(337f, 858f)
                close()
                moveTo(520f, 833f)
                quadTo(497f, 841f, 474.07f, 830.8f)
                quadTo(451.14f, 820.59f, 443f, 798f)
                lineTo(251f, 276f)
                quadTo(243f, 253f, 253.44f, 230.12f)
                quadTo(263.88f, 207.25f, 287f, 199f)
                lineTo(606f, 84f)
                quadTo(629f, 76f, 652.5f, 86f)
                quadTo(676f, 96f, 684f, 119f)
                lineTo(877f, 640f)
                quadTo(885f, 663f, 874.8f, 685.87f)
                quadTo(864.59f, 708.75f, 842f, 717f)
                lineTo(520f, 833f)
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
