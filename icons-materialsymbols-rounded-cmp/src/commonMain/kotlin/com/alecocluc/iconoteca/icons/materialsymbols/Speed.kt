package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Speed: ImageVector
    get() {
        if (_Speed != null) {
            return _Speed!!
        }
        _Speed = ImageVector.Builder(
            name = "Speed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(473.5f, 656.5f)
                quadTo(517f, 655f, 537f, 624f)
                lineTo(716f, 344f)
                quadTo(723f, 333f, 714.5f, 324.5f)
                quadTo(706f, 316f, 695f, 323f)
                lineTo(418f, 504f)
                quadTo(388f, 524f, 386f, 568f)
                quadTo(384f, 612f, 407f, 635f)
                quadTo(430f, 658f, 473.5f, 656.5f)
                close()
                moveTo(478f, 161f)
                quadTo(523f, 161f, 572.5f, 173f)
                quadTo(622f, 185f, 670f, 212f)
                quadTo(681f, 219f, 685f, 231.31f)
                quadTo(689f, 243.62f, 681f, 254.81f)
                quadTo(673f, 266f, 660.5f, 267.5f)
                quadTo(648f, 269f, 636f, 263f)
                quadTo(595f, 241f, 552.5f, 231f)
                quadTo(510f, 221f, 478f, 221f)
                quadTo(337.52f, 221f, 238.76f, 321.22f)
                quadTo(140f, 421.43f, 140f, 563.98f)
                quadTo(140f, 609f, 152.5f, 655f)
                quadTo(165f, 701f, 188f, 740f)
                lineTo(767f, 740f)
                quadTo(789f, 704f, 802f, 656f)
                quadTo(815f, 608f, 815f, 562f)
                quadTo(815f, 527f, 806f, 486.5f)
                quadTo(797f, 446f, 776f, 409f)
                quadTo(769f, 398f, 770.5f, 385f)
                quadTo(772f, 372f, 783f, 365f)
                quadTo(793.64f, 357f, 806.32f, 361f)
                quadTo(819f, 365f, 825f, 377f)
                quadTo(848f, 422f, 860.5f, 466.5f)
                quadTo(873f, 511f, 875f, 556f)
                quadTo(877f, 616f, 863f, 669f)
                quadTo(849f, 722f, 822f, 767f)
                quadTo(810f, 790f, 796.5f, 795f)
                quadTo(783f, 800f, 763f, 800f)
                lineTo(192f, 800f)
                quadTo(175f, 800f, 158.5f, 791.5f)
                quadTo(142f, 783f, 134f, 767f)
                quadTo(108f, 719f, 94f, 669.5f)
                quadTo(80f, 620f, 80f, 564f)
                quadTo(80f, 481f, 111.5f, 407.5f)
                quadTo(143f, 334f, 197f, 279.5f)
                quadTo(251f, 225f, 323.68f, 193f)
                quadTo(396.36f, 161f, 478f, 161f)
                close()
                moveTo(469f, 492f)
                close()
            }
        }.build()
        return _Speed!!
    }

@Suppress("ObjectPropertyName")
private var _Speed: ImageVector? = null
