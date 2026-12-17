package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ProductionQuantityLimits: ImageVector
    get() {
        if (_ProductionQuantityLimits != null) {
            return _ProductionQuantityLimits!!
        }
        _ProductionQuantityLimits = ImageVector.Builder(
            name = "ProductionQuantityLimits",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(450f, 240f)
                lineTo(450f, 40f)
                lineTo(510f, 40f)
                lineTo(510f, 240f)
                lineTo(450f, 240f)
                close()
                moveTo(446f, 376f)
                lineTo(446f, 308f)
                lineTo(514f, 308f)
                lineTo(514f, 376f)
                lineTo(446f, 376f)
                close()
            }
        }.build()
        return _ProductionQuantityLimits!!
    }

@Suppress("ObjectPropertyName")
private var _ProductionQuantityLimits: ImageVector? = null
