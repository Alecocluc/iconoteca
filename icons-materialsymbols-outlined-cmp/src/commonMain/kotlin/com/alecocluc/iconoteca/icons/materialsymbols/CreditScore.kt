package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CreditScore: ImageVector
    get() {
        if (_CreditScore != null) {
            return _CreditScore!!
        }
        _CreditScore = ImageVector.Builder(
            name = "CreditScore",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 320f)
                lineTo(820f, 320f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 320f)
                close()
                moveTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 459f)
                lineTo(140f, 459f)
                lineTo(140f, 740f)
                lineTo(373f, 740f)
                lineTo(373f, 800f)
                lineTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                close()
                moveTo(598f, 880f)
                lineTo(428f, 710f)
                lineTo(471f, 667f)
                lineTo(598f, 794f)
                lineTo(838f, 554f)
                lineTo(880f, 598f)
                lineTo(598f, 880f)
                close()
                moveTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(140f, 582f)
                lineTo(140f, 712f)
                lineTo(140f, 220f)
                close()
            }
        }.build()
        return _CreditScore!!
    }

@Suppress("ObjectPropertyName")
private var _CreditScore: ImageVector? = null
