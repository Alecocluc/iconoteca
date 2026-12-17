package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.RateReview: ImageVector
    get() {
        if (_RateReview != null) {
            return _RateReview!!
        }
        _RateReview = ImageVector.Builder(
            name = "RateReview",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 560f)
                lineTo(363f, 560f)
                lineTo(605f, 317f)
                lineTo(483f, 195f)
                lineTo(240f, 437f)
                lineTo(240f, 560f)
                close()
                moveTo(520f, 317f)
                lineTo(483f, 356f)
                lineTo(445f, 318f)
                lineTo(483f, 280f)
                lineTo(520f, 317f)
                close()
                moveTo(435f, 560f)
                lineTo(720f, 560f)
                lineTo(720f, 500f)
                lineTo(495f, 500f)
                lineTo(435f, 560f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 720f)
                lineTo(240f, 720f)
                lineTo(80f, 880f)
                close()
            }
        }.build()
        return _RateReview!!
    }

@Suppress("ObjectPropertyName")
private var _RateReview: ImageVector? = null
