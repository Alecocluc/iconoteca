package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Speed: ImageVector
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
                lineTo(753f, 285f)
                lineTo(418f, 504f)
                quadTo(388f, 524f, 386f, 568f)
                quadTo(384f, 612f, 407f, 635f)
                quadTo(430f, 658f, 473.5f, 656.5f)
                close()
                moveTo(478f, 161f)
                quadTo(535f, 161f, 597f, 179.5f)
                quadTo(659f, 198f, 716f, 243f)
                lineTo(664f, 280f)
                quadTo(619f, 250f, 567.5f, 235.5f)
                quadTo(516f, 221f, 477.98f, 221f)
                quadTo(337.51f, 221f, 238.75f, 321.22f)
                quadTo(140f, 421.43f, 140f, 563.98f)
                quadTo(140f, 609f, 152.5f, 655f)
                quadTo(165f, 701f, 188f, 740f)
                lineTo(767f, 740f)
                quadTo(789f, 704f, 802f, 656f)
                quadTo(815f, 608f, 815f, 562f)
                quadTo(815f, 520f, 802.5f, 471.5f)
                quadTo(790f, 423f, 758f, 382f)
                lineTo(797f, 330f)
                quadTo(835f, 386f, 854f, 442.5f)
                quadTo(873f, 499f, 875f, 556f)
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
