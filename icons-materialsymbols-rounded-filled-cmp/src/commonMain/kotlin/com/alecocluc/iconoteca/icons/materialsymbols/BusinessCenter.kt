package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BusinessCenter: ImageVector
    get() {
        if (_BusinessCenter != null) {
            return _BusinessCenter!!
        }
        _BusinessCenter = ImageVector.Builder(
            name = "BusinessCenter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(451f, 589f)
                lineTo(451f, 529f)
                lineTo(511f, 529f)
                lineTo(511f, 589f)
                lineTo(451f, 589f)
                close()
                moveTo(380f, 240f)
                lineTo(580f, 240f)
                lineTo(580f, 140f)
                lineTo(380f, 140f)
                lineTo(380f, 240f)
                close()
                moveTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 589f)
                lineTo(391f, 589f)
                lineTo(391f, 619f)
                quadTo(391f, 631.75f, 399.64f, 640.37f)
                quadTo(408.28f, 649f, 421.05f, 649f)
                lineTo(541.23f, 649f)
                quadTo(554f, 649f, 562.5f, 640.37f)
                quadTo(571f, 631.75f, 571f, 619f)
                lineTo(571f, 589f)
                lineTo(880f, 589f)
                lineTo(880f, 780f)
                quadTo(880f, 804f, 862f, 822f)
                quadTo(844f, 840f, 820f, 840f)
                lineTo(140f, 840f)
                close()
                moveTo(80f, 529f)
                lineTo(80f, 300f)
                quadTo(80f, 276f, 98f, 258f)
                quadTo(116f, 240f, 140f, 240f)
                lineTo(320f, 240f)
                lineTo(320f, 140f)
                quadTo(320f, 116f, 338f, 98f)
                quadTo(356f, 80f, 380f, 80f)
                lineTo(580f, 80f)
                quadTo(604f, 80f, 622f, 98f)
                quadTo(640f, 116f, 640f, 140f)
                lineTo(640f, 240f)
                lineTo(820f, 240f)
                quadTo(844f, 240f, 862f, 258f)
                quadTo(880f, 276f, 880f, 300f)
                lineTo(880f, 529f)
                lineTo(571f, 529f)
                lineTo(571f, 499f)
                quadTo(571f, 486.25f, 562.36f, 477.62f)
                quadTo(553.72f, 469f, 540.95f, 469f)
                lineTo(420.77f, 469f)
                quadTo(408f, 469f, 399.5f, 477.62f)
                quadTo(391f, 486.25f, 391f, 499f)
                lineTo(391f, 529f)
                lineTo(80f, 529f)
                close()
            }
        }.build()
        return _BusinessCenter!!
    }

@Suppress("ObjectPropertyName")
private var _BusinessCenter: ImageVector? = null
