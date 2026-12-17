package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.CreditCardOff: ImageVector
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
                lineTo(820f, 734f)
                lineTo(820f, 458f)
                lineTo(544f, 458f)
                lineTo(415f, 329f)
                lineTo(820f, 329f)
                lineTo(820f, 220f)
                lineTo(306f, 220f)
                lineTo(246f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740.16f)
                quadTo(880f, 751f, 876f, 761f)
                quadTo(872f, 771f, 865f, 779f)
                close()
                moveTo(401f, 486f)
                close()
                moveTo(563f, 477f)
                close()
                moveTo(372f, 458f)
                lineTo(140f, 458f)
                lineTo(140f, 740f)
                lineTo(654f, 740f)
                lineTo(372f, 458f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(160f, 160f)
                lineTo(220f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 329f)
                lineTo(243f, 329f)
                lineTo(47f, 133f)
                quadTo(38f, 123.93f, 38f, 111.47f)
                quadTo(38f, 99f, 47.05f, 90f)
                quadTo(56.11f, 81f, 68.55f, 81f)
                quadTo(81f, 81f, 90f, 90f)
                lineTo(835f, 835f)
                quadTo(844f, 844f, 844f, 856f)
                quadTo(844f, 868f, 834.95f, 877f)
                quadTo(825.89f, 886f, 813.45f, 886f)
                quadTo(801f, 886f, 792f, 877.03f)
                lineTo(714f, 800f)
                lineTo(140f, 800f)
                close()
            }
        }.build()
        return _CreditCardOff!!
    }

@Suppress("ObjectPropertyName")
private var _CreditCardOff: ImageVector? = null
