package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CardTravel: ImageVector
    get() {
        if (_CardTravel != null) {
            return _CardTravel!!
        }
        _CardTravel = ImageVector.Builder(
            name = "CardTravel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(293f, 240f)
                lineTo(293f, 140f)
                quadTo(293f, 115f, 310.5f, 97.5f)
                quadTo(328f, 80f, 353f, 80f)
                lineTo(606f, 80f)
                quadTo(631f, 80f, 648.5f, 97.5f)
                quadTo(666f, 115f, 666f, 140f)
                lineTo(666f, 240f)
                lineTo(820f, 240f)
                quadTo(845f, 240f, 862.5f, 257.5f)
                quadTo(880f, 275f, 880f, 300f)
                lineTo(880f, 780f)
                quadTo(880f, 805f, 862.5f, 822.5f)
                quadTo(845f, 840f, 820f, 840f)
                lineTo(140f, 840f)
                quadTo(115f, 840f, 97.5f, 822.5f)
                quadTo(80f, 805f, 80f, 780f)
                lineTo(80f, 300f)
                quadTo(80f, 275f, 97.5f, 257.5f)
                quadTo(115f, 240f, 140f, 240f)
                lineTo(293f, 240f)
                close()
                moveTo(353f, 240f)
                lineTo(606f, 240f)
                lineTo(606f, 140f)
                lineTo(353f, 140f)
                lineTo(353f, 240f)
                close()
                moveTo(140f, 683f)
                lineTo(820f, 683f)
                lineTo(820f, 575f)
                lineTo(140f, 575f)
                lineTo(140f, 683f)
                close()
            }
        }.build()
        return _CardTravel!!
    }

@Suppress("ObjectPropertyName")
private var _CardTravel: ImageVector? = null
