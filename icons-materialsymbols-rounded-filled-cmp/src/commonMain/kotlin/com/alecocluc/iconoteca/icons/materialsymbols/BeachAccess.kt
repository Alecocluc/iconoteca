package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BeachAccess: ImageVector
    get() {
        if (_BeachAccess != null) {
            return _BeachAccess!!
        }
        _BeachAccess = ImageVector.Builder(
            name = "BeachAccess",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(772f, 809f)
                lineTo(555f, 592f)
                quadTo(545f, 582f, 545f, 569f)
                quadTo(545f, 556f, 555f, 546f)
                quadTo(565f, 536f, 578f, 536f)
                quadTo(591f, 536f, 601f, 546f)
                lineTo(818f, 763f)
                quadTo(828f, 773f, 828f, 786f)
                quadTo(828f, 799f, 818f, 809f)
                quadTo(808f, 819f, 795f, 819f)
                quadTo(782f, 819f, 772f, 809f)
                close()
                moveTo(253f, 758f)
                quadTo(241f, 770f, 225.5f, 769f)
                quadTo(210f, 768f, 200f, 755f)
                quadTo(130f, 660f, 121.5f, 544.5f)
                quadTo(113f, 429f, 166f, 327f)
                quadTo(168f, 360f, 180.5f, 400.5f)
                quadTo(193f, 441f, 216f, 485f)
                quadTo(239f, 529f, 271f, 576f)
                quadTo(303f, 623f, 343f, 668f)
                lineTo(253f, 758f)
                close()
                moveTo(384f, 627f)
                quadTo(335f, 577f, 299f, 520.5f)
                quadTo(263f, 464f, 244.5f, 411.5f)
                quadTo(226f, 359f, 226f, 315f)
                quadTo(226f, 271f, 248f, 247f)
                quadTo(272f, 221f, 317.5f, 220f)
                quadTo(363f, 219f, 418f, 237f)
                quadTo(473f, 255f, 531f, 290.5f)
                quadTo(589f, 326f, 636f, 375f)
                lineTo(384f, 627f)
                close()
                moveTo(764f, 191f)
                quadTo(777f, 201f, 778f, 216.5f)
                quadTo(779f, 232f, 767f, 244f)
                lineTo(677f, 334f)
                quadTo(633f, 294f, 586.5f, 262f)
                quadTo(540f, 230f, 494.5f, 207.5f)
                quadTo(449f, 185f, 407f, 173f)
                quadTo(365f, 161f, 331f, 160f)
                quadTo(434f, 105f, 551f, 112.5f)
                quadTo(668f, 120f, 764f, 191f)
                close()
            }
        }.build()
        return _BeachAccess!!
    }

@Suppress("ObjectPropertyName")
private var _BeachAccess: ImageVector? = null
