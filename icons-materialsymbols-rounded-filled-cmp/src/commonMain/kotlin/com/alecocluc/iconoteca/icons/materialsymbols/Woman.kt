package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Woman: ImageVector
    get() {
        if (_Woman != null) {
            return _Woman!!
        }
        _Woman = ImageVector.Builder(
            name = "Woman",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(420f, 850f)
                lineTo(420f, 660f)
                lineTo(341f, 660f)
                quadTo(326f, 660f, 316.5f, 647.5f)
                quadTo(307f, 635f, 312f, 621f)
                lineTo(402f, 332f)
                quadTo(410f, 307f, 432f, 293.5f)
                quadTo(454f, 280f, 480f, 280f)
                quadTo(506f, 280f, 528f, 293.5f)
                quadTo(550f, 307f, 558f, 332f)
                lineTo(648f, 621f)
                quadTo(653f, 635f, 643.5f, 647.5f)
                quadTo(634f, 660f, 619f, 660f)
                lineTo(540f, 660f)
                lineTo(540f, 850f)
                quadTo(540f, 863f, 531.5f, 871.5f)
                quadTo(523f, 880f, 510f, 880f)
                lineTo(450f, 880f)
                quadTo(437f, 880f, 428.5f, 871.5f)
                quadTo(420f, 863f, 420f, 850f)
                close()
                moveTo(428.5f, 204.5f)
                quadTo(407f, 183f, 407f, 153f)
                quadTo(407f, 123f, 428.5f, 101.5f)
                quadTo(450f, 80f, 480f, 80f)
                quadTo(510f, 80f, 531.5f, 101.5f)
                quadTo(553f, 123f, 553f, 153f)
                quadTo(553f, 183f, 531.5f, 204.5f)
                quadTo(510f, 226f, 480f, 226f)
                quadTo(450f, 226f, 428.5f, 204.5f)
                close()
            }
        }.build()
        return _Woman!!
    }

@Suppress("ObjectPropertyName")
private var _Woman: ImageVector? = null
