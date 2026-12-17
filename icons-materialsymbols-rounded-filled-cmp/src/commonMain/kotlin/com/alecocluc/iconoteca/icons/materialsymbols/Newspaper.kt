package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Newspaper: ImageVector
    get() {
        if (_Newspaper != null) {
            return _Newspaper!!
        }
        _Newspaper = ImageVector.Builder(
            name = "Newspaper",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 840f)
                quadTo(115.25f, 840f, 97.63f, 822.37f)
                quadTo(80f, 804.75f, 80f, 780f)
                lineTo(80f, 138f)
                quadTo(80f, 132.75f, 84.5f, 130.87f)
                quadTo(89f, 129f, 93f, 133f)
                lineTo(147f, 187f)
                lineTo(202f, 131f)
                quadTo(206.64f, 126f, 212.82f, 126f)
                quadTo(219f, 126f, 224f, 131f)
                lineTo(280f, 187f)
                lineTo(336f, 131f)
                quadTo(340.64f, 126f, 346.82f, 126f)
                quadTo(353f, 126f, 358f, 131f)
                lineTo(413f, 187f)
                lineTo(469f, 131f)
                quadTo(473.64f, 126f, 479.82f, 126f)
                quadTo(486f, 126f, 491f, 131f)
                lineTo(547f, 187f)
                lineTo(602f, 131f)
                quadTo(606.64f, 126f, 612.82f, 126f)
                quadTo(619f, 126f, 624f, 131f)
                lineTo(680f, 187f)
                lineTo(736f, 131f)
                quadTo(740.64f, 126f, 746.82f, 126f)
                quadTo(753f, 126f, 758f, 131f)
                lineTo(813f, 187f)
                lineTo(867f, 133f)
                quadTo(871f, 129f, 875.5f, 130.87f)
                quadTo(880f, 132.75f, 880f, 138f)
                lineTo(880f, 780f)
                quadTo(880f, 804.75f, 862.38f, 822.37f)
                quadTo(844.75f, 840f, 820f, 840f)
                lineTo(140f, 840f)
                close()
                moveTo(140f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 500f)
                lineTo(140f, 500f)
                lineTo(140f, 780f)
                close()
                moveTo(510f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 670f)
                lineTo(510f, 670f)
                lineTo(510f, 780f)
                close()
                moveTo(510f, 610f)
                lineTo(820f, 610f)
                lineTo(820f, 500f)
                lineTo(510f, 500f)
                lineTo(510f, 610f)
                close()
                moveTo(140f, 440f)
                lineTo(820f, 440f)
                lineTo(820f, 320f)
                lineTo(140f, 320f)
                lineTo(140f, 440f)
                close()
            }
        }.build()
        return _Newspaper!!
    }

@Suppress("ObjectPropertyName")
private var _Newspaper: ImageVector? = null
