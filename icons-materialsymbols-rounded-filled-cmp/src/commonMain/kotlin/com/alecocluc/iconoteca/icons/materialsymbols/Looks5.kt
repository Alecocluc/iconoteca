package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Looks5: ImageVector
    get() {
        if (_Looks5 != null) {
            return _Looks5!!
        }
        _Looks5 = ImageVector.Builder(
            name = "Looks5",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(535f, 683f)
                quadTo(559f, 683f, 577f, 665f)
                quadTo(595f, 647f, 595f, 623f)
                lineTo(595f, 508f)
                quadTo(595f, 484f, 577f, 466f)
                quadTo(559f, 448f, 535f, 448f)
                lineTo(425f, 448f)
                lineTo(425f, 337f)
                lineTo(565f, 337f)
                quadTo(578f, 337f, 586.5f, 328.5f)
                quadTo(595f, 320f, 595f, 307f)
                quadTo(595f, 294f, 586.5f, 285.5f)
                quadTo(578f, 277f, 565f, 277f)
                lineTo(395f, 277f)
                quadTo(382f, 277f, 373.5f, 285.5f)
                quadTo(365f, 294f, 365f, 307f)
                lineTo(365f, 478f)
                quadTo(365f, 491f, 373.5f, 499.5f)
                quadTo(382f, 508f, 395f, 508f)
                lineTo(535f, 508f)
                lineTo(535f, 623f)
                lineTo(395f, 623f)
                quadTo(382f, 623f, 373.5f, 631.5f)
                quadTo(365f, 640f, 365f, 653f)
                quadTo(365f, 666f, 373.5f, 674.5f)
                quadTo(382f, 683f, 395f, 683f)
                lineTo(535f, 683f)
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
        return _Looks5!!
    }

@Suppress("ObjectPropertyName")
private var _Looks5: ImageVector? = null
