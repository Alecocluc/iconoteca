package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SportsFootball: ImageVector
    get() {
        if (_SportsFootball != null) {
            return _SportsFootball!!
        }
        _SportsFootball = ImageVector.Builder(
            name = "SportsFootball",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(482f, 478f)
                close()
                moveTo(371f, 775f)
                lineTo(184f, 588f)
                quadTo(176f, 630f, 178f, 684.5f)
                quadTo(180f, 739f, 188f, 768f)
                quadTo(217f, 776f, 273f, 779.5f)
                quadTo(329f, 783f, 371f, 775f)
                close()
                moveTo(445f, 764f)
                quadTo(507f, 752f, 561.5f, 724f)
                quadTo(616f, 696f, 656f, 656f)
                quadTo(695f, 617f, 722.5f, 564.5f)
                quadTo(750f, 512f, 764f, 445f)
                lineTo(515f, 196f)
                quadTo(452f, 210f, 397.5f, 237.5f)
                quadTo(343f, 265f, 304f, 304f)
                quadTo(265f, 343f, 238.5f, 397.5f)
                quadTo(212f, 452f, 196f, 515f)
                lineTo(445f, 764f)
                close()
                moveTo(776f, 372f)
                quadTo(784f, 330f, 782f, 275.5f)
                quadTo(780f, 221f, 772f, 192f)
                quadTo(743f, 184f, 687f, 180.5f)
                quadTo(631f, 177f, 589f, 185f)
                lineTo(776f, 372f)
                close()
                moveTo(296f, 840f)
                quadTo(242f, 840f, 199.5f, 832.5f)
                quadTo(157f, 825f, 146f, 814f)
                quadTo(135f, 803f, 127.5f, 760.5f)
                quadTo(120f, 718f, 120f, 664f)
                quadTo(120f, 539f, 156f, 431.5f)
                quadTo(192f, 324f, 258f, 258f)
                quadTo(324f, 192f, 431.5f, 156f)
                quadTo(539f, 120f, 664f, 120f)
                quadTo(718f, 120f, 760.5f, 127.5f)
                quadTo(803f, 135f, 814f, 146f)
                quadTo(825f, 157f, 832.5f, 199.5f)
                quadTo(840f, 242f, 840f, 296f)
                quadTo(840f, 421f, 804f, 528.5f)
                quadTo(768f, 636f, 702f, 702f)
                quadTo(636f, 768f, 528.5f, 804f)
                quadTo(421f, 840f, 296f, 840f)
                close()
                moveTo(347f, 571f)
                lineTo(571f, 347f)
                quadTo(580f, 338f, 592f, 338f)
                quadTo(604f, 338f, 613f, 347f)
                quadTo(622f, 356f, 622f, 368f)
                quadTo(622f, 380f, 613f, 389f)
                lineTo(389f, 613f)
                quadTo(380f, 622f, 368f, 622f)
                quadTo(356f, 622f, 347f, 613f)
                quadTo(338f, 604f, 338f, 592f)
                quadTo(338f, 580f, 347f, 571f)
                close()
            }
        }.build()
        return _SportsFootball!!
    }

@Suppress("ObjectPropertyName")
private var _SportsFootball: ImageVector? = null
