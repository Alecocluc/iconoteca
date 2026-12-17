package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Beenhere: ImageVector
    get() {
        if (_Beenhere != null) {
            return _Beenhere!!
        }
        _Beenhere = ImageVector.Builder(
            name = "Beenhere",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(461f, 902f)
                quadTo(452f, 899f, 444f, 893f)
                lineTo(184f, 698f)
                quadTo(173f, 690f, 166.5f, 677f)
                quadTo(160f, 664f, 160f, 650f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 650f)
                quadTo(800f, 664f, 793.5f, 677f)
                quadTo(787f, 690f, 776f, 698f)
                lineTo(516f, 893f)
                quadTo(508f, 899f, 499f, 902f)
                quadTo(490f, 905f, 480f, 905f)
                quadTo(470f, 905f, 461f, 902f)
                close()
                moveTo(437f, 516f)
                lineTo(359f, 438f)
                quadTo(350f, 429f, 338f, 429f)
                quadTo(326f, 429f, 317f, 438f)
                quadTo(308f, 447f, 308f, 459f)
                quadTo(308f, 471f, 317f, 480f)
                lineTo(417f, 579f)
                quadTo(426f, 588f, 438f, 588f)
                quadTo(450f, 588f, 459f, 579f)
                lineTo(643f, 395f)
                quadTo(652f, 386f, 651.5f, 374f)
                quadTo(651f, 362f, 642f, 353f)
                quadTo(633f, 344f, 621f, 344f)
                quadTo(609f, 344f, 600f, 353f)
                lineTo(437f, 516f)
                close()
            }
        }.build()
        return _Beenhere!!
    }

@Suppress("ObjectPropertyName")
private var _Beenhere: ImageVector? = null
