package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SportsFootball: ImageVector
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
                moveTo(425f, 829f)
                quadTo(304f, 849f, 230.5f, 837f)
                quadTo(157f, 825f, 146f, 814f)
                quadTo(135f, 803f, 123f, 727.5f)
                quadTo(111f, 652f, 131f, 535f)
                lineTo(425f, 829f)
                close()
                moveTo(495f, 814f)
                lineTo(146f, 465f)
                quadTo(161f, 407f, 190f, 352f)
                quadTo(219f, 297f, 258f, 258f)
                quadTo(297f, 219f, 353.5f, 189.5f)
                quadTo(410f, 160f, 465f, 146f)
                lineTo(814f, 495f)
                quadTo(800f, 552f, 770.5f, 607.5f)
                quadTo(741f, 663f, 702f, 702f)
                quadTo(662f, 742f, 607.5f, 771f)
                quadTo(553f, 800f, 495f, 814f)
                close()
                moveTo(389f, 613f)
                lineTo(613f, 389f)
                quadTo(622f, 380f, 622f, 368f)
                quadTo(622f, 356f, 613f, 347f)
                quadTo(604f, 338f, 592f, 338f)
                quadTo(580f, 338f, 571f, 347f)
                lineTo(347f, 571f)
                quadTo(338f, 580f, 338f, 592f)
                quadTo(338f, 604f, 347f, 613f)
                quadTo(356f, 622f, 368f, 622f)
                quadTo(380f, 622f, 389f, 613f)
                close()
                moveTo(829f, 425f)
                lineTo(535f, 131f)
                quadTo(658f, 111f, 730.5f, 123f)
                quadTo(803f, 135f, 814f, 146f)
                quadTo(825f, 157f, 837f, 231f)
                quadTo(849f, 305f, 829f, 425f)
                close()
            }
        }.build()
        return _SportsFootball!!
    }

@Suppress("ObjectPropertyName")
private var _SportsFootball: ImageVector? = null
