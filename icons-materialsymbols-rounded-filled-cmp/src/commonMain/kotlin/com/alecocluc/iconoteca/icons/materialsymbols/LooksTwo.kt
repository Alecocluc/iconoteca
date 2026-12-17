package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LooksTwo: ImageVector
    get() {
        if (_LooksTwo != null) {
            return _LooksTwo!!
        }
        _LooksTwo = ImageVector.Builder(
            name = "LooksTwo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(425f, 623f)
                lineTo(425f, 508f)
                lineTo(535f, 508f)
                quadTo(559f, 508f, 577f, 490f)
                quadTo(595f, 472f, 595f, 448f)
                lineTo(595f, 337f)
                quadTo(595f, 313f, 577f, 295f)
                quadTo(559f, 277f, 535f, 277f)
                lineTo(395f, 277f)
                quadTo(382f, 277f, 373.5f, 285.5f)
                quadTo(365f, 294f, 365f, 307f)
                quadTo(365f, 320f, 373.5f, 328.5f)
                quadTo(382f, 337f, 395f, 337f)
                lineTo(535f, 337f)
                lineTo(535f, 448f)
                lineTo(425f, 448f)
                quadTo(401f, 448f, 383f, 466f)
                quadTo(365f, 484f, 365f, 508f)
                lineTo(365f, 653f)
                quadTo(365f, 666f, 373.5f, 674.5f)
                quadTo(382f, 683f, 395f, 683f)
                lineTo(565f, 683f)
                quadTo(578f, 683f, 586.5f, 674.5f)
                quadTo(595f, 666f, 595f, 653f)
                quadTo(595f, 640f, 586.5f, 631.5f)
                quadTo(578f, 623f, 565f, 623f)
                lineTo(425f, 623f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
            }
        }.build()
        return _LooksTwo!!
    }

@Suppress("ObjectPropertyName")
private var _LooksTwo: ImageVector? = null
