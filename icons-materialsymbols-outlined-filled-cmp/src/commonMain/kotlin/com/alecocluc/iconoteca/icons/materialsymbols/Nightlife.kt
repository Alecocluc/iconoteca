package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Nightlife: ImageVector
    get() {
        if (_Nightlife != null) {
            return _Nightlife!!
        }
        _Nightlife = ImageVector.Builder(
            name = "Nightlife",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(177f, 800f)
                lineTo(177f, 740f)
                lineTo(261f, 740f)
                lineTo(261f, 536f)
                lineTo(40f, 200f)
                lineTo(542f, 200f)
                lineTo(321f, 536f)
                lineTo(321f, 740f)
                lineTo(405f, 740f)
                lineTo(405f, 800f)
                lineTo(177f, 800f)
                close()
                moveTo(200f, 346f)
                lineTo(382f, 346f)
                lineTo(437f, 260f)
                lineTo(145f, 260f)
                lineTo(200f, 346f)
                close()
                moveTo(552.5f, 767.5f)
                quadTo(520f, 735f, 520f, 685f)
                quadTo(520f, 635f, 552.5f, 602.5f)
                quadTo(585f, 570f, 635f, 570f)
                quadTo(650f, 570f, 663.5f, 573f)
                quadTo(677f, 576f, 690f, 581f)
                lineTo(690f, 200f)
                lineTo(880f, 200f)
                lineTo(880f, 299f)
                lineTo(750f, 299f)
                lineTo(750f, 685f)
                quadTo(750f, 735f, 717.5f, 767.5f)
                quadTo(685f, 800f, 635f, 800f)
                quadTo(585f, 800f, 552.5f, 767.5f)
                close()
            }
        }.build()
        return _Nightlife!!
    }

@Suppress("ObjectPropertyName")
private var _Nightlife: ImageVector? = null
