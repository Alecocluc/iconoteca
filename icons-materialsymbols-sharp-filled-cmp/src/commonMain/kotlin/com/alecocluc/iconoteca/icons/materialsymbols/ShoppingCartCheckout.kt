package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ShoppingCartCheckout: ImageVector
    get() {
        if (_ShoppingCartCheckout != null) {
            return _ShoppingCartCheckout!!
        }
        _ShoppingCartCheckout = ImageVector.Builder(
            name = "ShoppingCartCheckout",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 386f)
                lineTo(438f, 344f)
                lineTo(512f, 270f)
                lineTo(330f, 270f)
                lineTo(330f, 210f)
                lineTo(512f, 210f)
                lineTo(438f, 136f)
                lineTo(480f, 94f)
                lineTo(626f, 240f)
                lineTo(480f, 386f)
                close()
                moveTo(239f, 859f)
                quadTo(218f, 838f, 218f, 808f)
                quadTo(218f, 778f, 239f, 757f)
                quadTo(260f, 736f, 290f, 736f)
                quadTo(320f, 736f, 341f, 757f)
                quadTo(362f, 778f, 362f, 808f)
                quadTo(362f, 838f, 341f, 859f)
                quadTo(320f, 880f, 290f, 880f)
                quadTo(260f, 880f, 239f, 859f)
                close()
                moveTo(643f, 859f)
                quadTo(622f, 838f, 622f, 808f)
                quadTo(622f, 778f, 643f, 757f)
                quadTo(664f, 736f, 694f, 736f)
                quadTo(724f, 736f, 745f, 757f)
                quadTo(766f, 778f, 766f, 808f)
                quadTo(766f, 838f, 745f, 859f)
                quadTo(724f, 880f, 694f, 880f)
                quadTo(664f, 880f, 643f, 859f)
                close()
                moveTo(62f, 140f)
                lineTo(62f, 80f)
                lineTo(178f, 80f)
                lineTo(348f, 444f)
                lineTo(636f, 444f)
                lineTo(796f, 164f)
                lineTo(863f, 164f)
                lineTo(679f, 509f)
                lineTo(331f, 509f)
                lineTo(275f, 613f)
                lineTo(766f, 613f)
                lineTo(766f, 673f)
                lineTo(175f, 673f)
                lineTo(288f, 464f)
                lineTo(140f, 140f)
                lineTo(62f, 140f)
                close()
            }
        }.build()
        return _ShoppingCartCheckout!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingCartCheckout: ImageVector? = null
