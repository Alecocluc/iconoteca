package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.CardTravel: ImageVector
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
                moveTo(140f, 683f)
                lineTo(140f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 683f)
                lineTo(140f, 683f)
                close()
                moveTo(293f, 240f)
                lineTo(293f, 140f)
                quadTo(293f, 116f, 311f, 98f)
                quadTo(329f, 80f, 353f, 80f)
                lineTo(606f, 80f)
                quadTo(630f, 80f, 648f, 98f)
                quadTo(666f, 116f, 666f, 140f)
                lineTo(666f, 240f)
                lineTo(820f, 240f)
                quadTo(844f, 240f, 862f, 258f)
                quadTo(880f, 276f, 880f, 300f)
                lineTo(880f, 780f)
                quadTo(880f, 804f, 862f, 822f)
                quadTo(844f, 840f, 820f, 840f)
                lineTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 300f)
                quadTo(80f, 276f, 98f, 258f)
                quadTo(116f, 240f, 140f, 240f)
                lineTo(293f, 240f)
                close()
                moveTo(140f, 575f)
                lineTo(820f, 575f)
                lineTo(820f, 300f)
                lineTo(666f, 300f)
                lineTo(666f, 345f)
                quadTo(666f, 357.75f, 657.32f, 366.37f)
                quadTo(648.65f, 375f, 635.82f, 375f)
                quadTo(623f, 375f, 614.5f, 366.37f)
                quadTo(606f, 357.75f, 606f, 345f)
                lineTo(606f, 300f)
                lineTo(353f, 300f)
                lineTo(353f, 345f)
                quadTo(353f, 357.75f, 344.32f, 366.37f)
                quadTo(335.65f, 375f, 322.82f, 375f)
                quadTo(310f, 375f, 301.5f, 366.37f)
                quadTo(293f, 357.75f, 293f, 345f)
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
