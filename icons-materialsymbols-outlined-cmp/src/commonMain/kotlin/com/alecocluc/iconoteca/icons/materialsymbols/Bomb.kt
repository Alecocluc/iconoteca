package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Bomb: ImageVector
    get() {
        if (_Bomb != null) {
            return _Bomb!!
        }
        _Bomb = ImageVector.Builder(
            name = "Bomb",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(346f, 912f)
                quadTo(221f, 912f, 133.5f, 823.5f)
                quadTo(46f, 735f, 46f, 610f)
                quadTo(46f, 485f, 133f, 398.5f)
                quadTo(220f, 312f, 345f, 312f)
                lineTo(357f, 312f)
                lineTo(391f, 252f)
                quadTo(400f, 235f, 418f, 230.5f)
                quadTo(436f, 226f, 453f, 235f)
                lineTo(505f, 265f)
                lineTo(510f, 257f)
                quadTo(533f, 218f, 576.5f, 206.5f)
                quadTo(620f, 195f, 660f, 217f)
                lineTo(686f, 232f)
                lineTo(656f, 284f)
                lineTo(630f, 269f)
                quadTo(612f, 258f, 591.5f, 263.5f)
                quadTo(571f, 269f, 561f, 287f)
                lineTo(557f, 295f)
                lineTo(618f, 330f)
                quadTo(634f, 340f, 639f, 357.5f)
                quadTo(644f, 375f, 634f, 391f)
                lineTo(600f, 452f)
                quadTo(623f, 488f, 634.5f, 528.5f)
                quadTo(646f, 569f, 646f, 612f)
                quadTo(646f, 737f, 558.5f, 824.5f)
                quadTo(471f, 912f, 346f, 912f)
                close()
                moveTo(346f, 852f)
                quadTo(445f, 852f, 515.5f, 781.5f)
                quadTo(586f, 711f, 586f, 612f)
                quadTo(586f, 579f, 576.5f, 546f)
                quadTo(567f, 513f, 548f, 483f)
                lineTo(529f, 453f)
                lineTo(575f, 374f)
                lineTo(436f, 294f)
                lineTo(391f, 372f)
                lineTo(345f, 372f)
                quadTo(245f, 372f, 175f, 442.5f)
                quadTo(105f, 513f, 105f, 610f)
                quadTo(105f, 711f, 175.5f, 781.5f)
                quadTo(246f, 852f, 346f, 852f)
                close()
                moveTo(820f, 342f)
                lineTo(820f, 282f)
                lineTo(920f, 282f)
                lineTo(920f, 342f)
                lineTo(820f, 342f)
                close()
                moveTo(590f, 112f)
                lineTo(590f, 12f)
                lineTo(650f, 12f)
                lineTo(650f, 112f)
                lineTo(590f, 112f)
                close()
                moveTo(785f, 189f)
                lineTo(743f, 147f)
                lineTo(814f, 76f)
                lineTo(856f, 118f)
                lineTo(785f, 189f)
                close()
                moveTo(346f, 612f)
                close()
            }
        }.build()
        return _Bomb!!
    }

@Suppress("ObjectPropertyName")
private var _Bomb: ImageVector? = null
