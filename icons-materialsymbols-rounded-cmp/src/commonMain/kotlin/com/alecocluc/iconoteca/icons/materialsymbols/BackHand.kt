package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BackHand: ImageVector
    get() {
        if (_BackHand != null) {
            return _BackHand!!
        }
        _BackHand = ImageVector.Builder(
            name = "BackHand",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(507f, 920f)
                quadTo(414f, 920f, 335.5f, 872.5f)
                quadTo(257f, 825f, 209f, 745f)
                lineTo(72f, 517f)
                quadTo(67f, 508f, 68f, 498f)
                quadTo(69f, 488f, 77f, 480f)
                lineTo(80f, 477f)
                quadTo(96f, 461f, 118f, 459.5f)
                quadTo(140f, 458f, 158f, 471f)
                lineTo(280f, 561f)
                lineTo(280f, 150f)
                quadTo(280f, 138f, 288.5f, 129f)
                quadTo(297f, 120f, 310f, 120f)
                quadTo(322f, 120f, 331f, 129f)
                quadTo(340f, 138f, 340f, 150f)
                lineTo(340f, 619f)
                quadTo(340f, 638f, 323.5f, 646f)
                quadTo(307f, 654f, 292f, 643f)
                lineTo(161f, 546f)
                lineTo(259f, 710f)
                quadTo(297f, 779f, 363f, 819.5f)
                quadTo(429f, 860f, 507f, 860f)
                quadTo(620f, 860f, 700f, 782f)
                quadTo(780f, 704f, 780f, 592f)
                lineTo(780f, 190f)
                quadTo(780f, 178f, 788.5f, 169f)
                quadTo(797f, 160f, 810f, 160f)
                quadTo(822f, 160f, 831f, 169f)
                quadTo(840f, 178f, 840f, 190f)
                lineTo(840f, 592f)
                quadTo(840f, 729f, 742.5f, 824.5f)
                quadTo(645f, 920f, 507f, 920f)
                close()
                moveTo(477f, 40f)
                quadTo(490f, 40f, 498.5f, 49f)
                quadTo(507f, 58f, 507f, 70f)
                lineTo(507f, 440f)
                quadTo(507f, 453f, 498.5f, 461.5f)
                quadTo(490f, 470f, 477f, 470f)
                quadTo(464f, 470f, 455.5f, 461.5f)
                quadTo(447f, 453f, 447f, 440f)
                lineTo(447f, 70f)
                quadTo(447f, 58f, 456f, 49f)
                quadTo(465f, 40f, 477f, 40f)
                close()
                moveTo(644f, 80f)
                quadTo(656f, 80f, 665f, 89f)
                quadTo(674f, 98f, 674f, 110f)
                lineTo(674f, 440f)
                quadTo(674f, 453f, 665.5f, 461.5f)
                quadTo(657f, 470f, 644f, 470f)
                quadTo(631f, 470f, 622.5f, 461.5f)
                quadTo(614f, 453f, 614f, 440f)
                lineTo(614f, 110f)
                quadTo(614f, 98f, 622.5f, 89f)
                quadTo(631f, 80f, 644f, 80f)
                close()
                moveTo(471f, 665f)
                close()
            }
        }.build()
        return _BackHand!!
    }

@Suppress("ObjectPropertyName")
private var _BackHand: ImageVector? = null
