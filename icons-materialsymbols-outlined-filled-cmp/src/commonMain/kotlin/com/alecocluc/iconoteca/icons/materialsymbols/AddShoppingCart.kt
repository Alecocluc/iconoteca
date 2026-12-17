package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AddShoppingCart: ImageVector
    get() {
        if (_AddShoppingCart != null) {
            return _AddShoppingCart!!
        }
        _AddShoppingCart = ImageVector.Builder(
            name = "AddShoppingCart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(465f, 347f)
                lineTo(465f, 224f)
                lineTo(341f, 224f)
                lineTo(341f, 164f)
                lineTo(465f, 164f)
                lineTo(465f, 41f)
                lineTo(525f, 41f)
                lineTo(525f, 164f)
                lineTo(648f, 164f)
                lineTo(648f, 224f)
                lineTo(525f, 224f)
                lineTo(525f, 347f)
                lineTo(465f, 347f)
                close()
                moveTo(239f, 858.79f)
                quadTo(218f, 837.58f, 218f, 807.79f)
                quadTo(218f, 778f, 239.21f, 757f)
                quadTo(260.42f, 736f, 290.21f, 736f)
                quadTo(320f, 736f, 341f, 757.21f)
                quadTo(362f, 778.42f, 362f, 808.21f)
                quadTo(362f, 838f, 340.79f, 859f)
                quadTo(319.58f, 880f, 289.79f, 880f)
                quadTo(260f, 880f, 239f, 858.79f)
                close()
                moveTo(643f, 858.79f)
                quadTo(622f, 837.58f, 622f, 807.79f)
                quadTo(622f, 778f, 643.21f, 757f)
                quadTo(664.42f, 736f, 694.21f, 736f)
                quadTo(724f, 736f, 745f, 757.21f)
                quadTo(766f, 778.42f, 766f, 808.21f)
                quadTo(766f, 838f, 744.79f, 859f)
                quadTo(723.58f, 880f, 693.79f, 880f)
                quadTo(664f, 880f, 643f, 858.79f)
                close()
                moveTo(62f, 140f)
                lineTo(62f, 80f)
                lineTo(178f, 80f)
                lineTo(348f, 444f)
                lineTo(635.71f, 444f)
                lineTo(796f, 164f)
                lineTo(863f, 164f)
                lineTo(701f, 467f)
                quadTo(690f, 486f, 672.44f, 497.5f)
                quadTo(654.88f, 509f, 634f, 509f)
                lineTo(331f, 509f)
                lineTo(275f, 613f)
                lineTo(766f, 613f)
                lineTo(766f, 673f)
                lineTo(284f, 673f)
                quadTo(246.34f, 673f, 226.67f, 643f)
                quadTo(207f, 613f, 224f, 582f)
                lineTo(288f, 464f)
                lineTo(140f, 140f)
                lineTo(62f, 140f)
                close()
            }
        }.build()
        return _AddShoppingCart!!
    }

@Suppress("ObjectPropertyName")
private var _AddShoppingCart: ImageVector? = null
