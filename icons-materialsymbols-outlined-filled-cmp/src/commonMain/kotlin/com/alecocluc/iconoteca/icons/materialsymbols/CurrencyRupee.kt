package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CurrencyRupee: ImageVector
    get() {
        if (_CurrencyRupee != null) {
            return _CurrencyRupee!!
        }
        _CurrencyRupee = ImageVector.Builder(
            name = "CurrencyRupee",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(564f, 840f)
                lineTo(290f, 556f)
                lineTo(290f, 490f)
                lineTo(420f, 490f)
                quadTo(477f, 490f, 520f, 453f)
                quadTo(563f, 416f, 570f, 350f)
                lineTo(240f, 350f)
                lineTo(240f, 290f)
                lineTo(565f, 290f)
                quadTo(552f, 242f, 511.5f, 211f)
                quadTo(471f, 180f, 420f, 180f)
                lineTo(240f, 180f)
                lineTo(240f, 120f)
                lineTo(720f, 120f)
                lineTo(720f, 180f)
                lineTo(566f, 180f)
                quadTo(589f, 200f, 605f, 231f)
                quadTo(621f, 262f, 628f, 290f)
                lineTo(720f, 290f)
                lineTo(720f, 350f)
                lineTo(630f, 350f)
                quadTo(622f, 441f, 562.5f, 495.5f)
                quadTo(503f, 550f, 420f, 550f)
                lineTo(368f, 550f)
                lineTo(647f, 840f)
                lineTo(564f, 840f)
                close()
            }
        }.build()
        return _CurrencyRupee!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyRupee: ImageVector? = null
