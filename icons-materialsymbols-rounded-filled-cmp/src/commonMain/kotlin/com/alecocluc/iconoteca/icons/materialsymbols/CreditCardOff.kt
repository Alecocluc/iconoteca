package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CreditCardOff: ImageVector
    get() {
        if (_CreditCardOff != null) {
            return _CreditCardOff!!
        }
        _CreditCardOff = ImageVector.Builder(
            name = "CreditCardOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(865f, 779f)
                lineTo(544f, 458f)
                lineTo(820f, 458f)
                lineTo(820f, 329f)
                lineTo(415f, 329f)
                lineTo(246f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 751f, 876f, 761f)
                quadTo(872f, 771f, 865f, 779f)
                close()
                moveTo(140f, 458f)
                lineTo(372f, 458f)
                lineTo(243f, 329f)
                lineTo(140f, 329f)
                lineTo(140f, 458f)
                close()
                moveTo(792f, 877f)
                lineTo(714f, 800f)
                lineTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(160f, 160f)
                lineTo(220f, 220f)
                lineTo(134f, 220f)
                lineTo(47f, 133f)
                quadTo(38f, 124f, 38f, 111.5f)
                quadTo(38f, 99f, 47f, 90f)
                quadTo(56f, 81f, 68.5f, 81f)
                quadTo(81f, 81f, 90f, 90f)
                lineTo(835f, 835f)
                quadTo(844f, 844f, 844f, 856f)
                quadTo(844f, 868f, 835f, 877f)
                quadTo(826f, 886f, 813.5f, 886f)
                quadTo(801f, 886f, 792f, 877f)
                close()
            }
        }.build()
        return _CreditCardOff!!
    }

@Suppress("ObjectPropertyName")
private var _CreditCardOff: ImageVector? = null
