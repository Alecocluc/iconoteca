package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.EmojiObjects: ImageVector
    get() {
        if (_EmojiObjects != null) {
            return _EmojiObjects!!
        }
        _EmojiObjects = ImageVector.Builder(
            name = "EmojiObjects",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(453f, 880f, 432.5f, 867f)
                quadTo(412f, 854f, 406f, 831f)
                lineTo(392f, 831f)
                quadTo(368f, 831f, 350f, 813f)
                quadTo(332f, 795f, 332f, 771f)
                lineTo(332f, 628f)
                quadTo(266f, 585f, 228f, 518f)
                quadTo(190f, 451f, 190f, 370f)
                quadTo(190f, 249f, 274.5f, 164.5f)
                quadTo(359f, 80f, 480f, 80f)
                quadTo(601f, 80f, 685.5f, 164.5f)
                quadTo(770f, 249f, 770f, 370f)
                quadTo(770f, 451f, 732f, 518f)
                quadTo(694f, 585f, 628f, 628f)
                lineTo(628f, 771f)
                quadTo(628f, 795f, 610f, 813f)
                quadTo(592f, 831f, 568f, 831f)
                lineTo(554f, 831f)
                quadTo(548f, 854f, 527.5f, 867f)
                quadTo(507f, 880f, 480f, 880f)
                close()
                moveTo(392f, 771f)
                lineTo(568f, 771f)
                lineTo(568f, 727f)
                lineTo(392f, 727f)
                lineTo(392f, 771f)
                close()
                moveTo(392f, 687f)
                lineTo(568f, 687f)
                lineTo(568f, 647f)
                lineTo(392f, 647f)
                lineTo(392f, 687f)
                close()
                moveTo(383f, 587f)
                lineTo(457f, 587f)
                lineTo(457f, 450f)
                lineTo(380f, 373f)
                quadTo(373f, 366f, 373.5f, 357.5f)
                quadTo(374f, 349f, 381f, 342f)
                quadTo(388f, 335f, 396.5f, 335f)
                quadTo(405f, 335f, 412f, 342f)
                lineTo(480f, 411f)
                lineTo(549f, 342f)
                quadTo(556f, 335f, 564.5f, 335.5f)
                quadTo(573f, 336f, 580f, 343f)
                quadTo(587f, 350f, 587f, 358f)
                quadTo(587f, 366f, 580f, 373f)
                lineTo(503f, 450f)
                lineTo(503f, 587f)
                lineTo(577f, 587f)
                quadTo(637f, 559f, 673.5f, 500f)
                quadTo(710f, 441f, 710f, 370f)
                quadTo(710f, 273f, 643.5f, 206.5f)
                quadTo(577f, 140f, 480f, 140f)
                quadTo(383f, 140f, 316.5f, 206.5f)
                quadTo(250f, 273f, 250f, 370f)
                quadTo(250f, 441f, 286.5f, 500f)
                quadTo(323f, 559f, 383f, 587f)
                close()
                moveTo(480f, 411f)
                close()
                moveTo(480f, 363f)
                close()
            }
        }.build()
        return _EmojiObjects!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiObjects: ImageVector? = null
