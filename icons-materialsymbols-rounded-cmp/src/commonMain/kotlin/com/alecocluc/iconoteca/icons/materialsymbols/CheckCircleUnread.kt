package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.CheckCircleUnread: ImageVector
    get() {
        if (_CheckCircleUnread != null) {
            return _CheckCircleUnread!!
        }
        _CheckCircleUnread = ImageVector.Builder(
            name = "CheckCircleUnread",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 480f)
                close()
                moveTo(692f, 268f)
                quadTo(660f, 236f, 660f, 190f)
                quadTo(660f, 144f, 692f, 112f)
                quadTo(724f, 80f, 770f, 80f)
                quadTo(816f, 80f, 848f, 112f)
                quadTo(880f, 144f, 880f, 190f)
                quadTo(880f, 236f, 848f, 268f)
                quadTo(816f, 300f, 770f, 300f)
                quadTo(724f, 300f, 692f, 268f)
                close()
                moveTo(324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(504f, 80f, 528f, 83f)
                quadTo(552f, 86f, 575f, 92f)
                quadTo(587f, 95f, 592f, 106f)
                quadTo(597f, 117f, 593f, 128f)
                quadTo(588f, 140f, 577.5f, 146f)
                quadTo(567f, 152f, 555f, 149f)
                quadTo(536f, 145f, 517.5f, 142.5f)
                quadTo(499f, 140f, 480f, 140f)
                quadTo(338f, 140f, 239f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 622f, 239f, 721f)
                quadTo(338f, 820f, 480f, 820f)
                quadTo(622f, 820f, 721f, 721f)
                quadTo(820f, 622f, 820f, 480f)
                quadTo(820f, 461f, 817.5f, 442f)
                quadTo(815f, 423f, 811f, 405f)
                quadTo(808f, 393f, 814f, 382.5f)
                quadTo(820f, 372f, 832f, 367f)
                quadTo(843f, 363f, 854f, 368f)
                quadTo(865f, 373f, 868f, 385f)
                quadTo(874f, 408f, 877f, 432f)
                quadTo(880f, 456f, 880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                close()
                moveTo(421f, 571f)
                lineTo(323f, 473f)
                quadTo(314f, 464f, 301f, 464f)
                quadTo(288f, 464f, 278f, 474f)
                quadTo(269f, 483f, 269f, 496f)
                quadTo(269f, 509f, 278f, 518f)
                lineTo(400f, 641f)
                quadTo(409f, 650f, 421f, 650f)
                quadTo(433f, 650f, 442f, 641f)
                lineTo(680f, 403f)
                quadTo(691f, 392f, 689.5f, 379f)
                quadTo(688f, 366f, 680f, 358f)
                quadTo(672f, 350f, 659f, 348f)
                quadTo(646f, 346f, 635f, 357f)
                lineTo(421f, 571f)
                close()
            }
        }.build()
        return _CheckCircleUnread!!
    }

@Suppress("ObjectPropertyName")
private var _CheckCircleUnread: ImageVector? = null
