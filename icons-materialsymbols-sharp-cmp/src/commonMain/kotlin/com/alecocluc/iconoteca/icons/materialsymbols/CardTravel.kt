package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.CardTravel: ImageVector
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
                moveTo(140f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 683f)
                lineTo(140f, 683f)
                lineTo(140f, 780f)
                close()
                moveTo(80f, 840f)
                lineTo(80f, 240f)
                lineTo(293f, 240f)
                lineTo(293f, 80f)
                lineTo(666f, 80f)
                lineTo(666f, 240f)
                lineTo(880f, 240f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(140f, 575f)
                lineTo(820f, 575f)
                lineTo(820f, 300f)
                lineTo(666f, 300f)
                lineTo(666f, 375f)
                lineTo(606f, 375f)
                lineTo(606f, 300f)
                lineTo(353f, 300f)
                lineTo(353f, 375f)
                lineTo(293f, 375f)
                lineTo(293f, 300f)
                lineTo(140f, 300f)
                lineTo(140f, 575f)
                close()
                moveTo(353f, 240f)
                lineTo(606f, 240f)
                lineTo(606f, 140f)
                lineTo(353f, 140f)
                lineTo(353f, 240f)
                close()
                moveTo(140f, 780f)
                lineTo(140f, 300f)
                lineTo(140f, 375f)
                lineTo(140f, 300f)
                lineTo(140f, 375f)
                lineTo(140f, 300f)
                lineTo(140f, 780f)
                close()
            }
        }.build()
        return _CardTravel!!
    }

@Suppress("ObjectPropertyName")
private var _CardTravel: ImageVector? = null
