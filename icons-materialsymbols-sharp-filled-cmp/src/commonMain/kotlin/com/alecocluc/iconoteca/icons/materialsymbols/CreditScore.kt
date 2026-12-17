package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.CreditScore: ImageVector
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
                moveTo(598f, 880f)
                lineTo(428f, 710f)
                lineTo(471f, 667f)
                lineTo(598f, 794f)
                lineTo(838f, 554f)
                lineTo(880f, 598f)
                lineTo(598f, 880f)
                close()
                moveTo(140f, 459f)
                lineTo(820f, 459f)
                lineTo(820f, 320f)
                lineTo(140f, 320f)
                lineTo(140f, 459f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 459f)
                lineTo(848f, 459f)
                lineTo(598f, 712f)
                lineTo(471f, 582f)
                lineTo(343f, 710f)
                lineTo(373f, 740f)
                lineTo(373f, 800f)
                lineTo(80f, 800f)
                close()
            }
        }.build()
        return _CreditScore!!
    }

@Suppress("ObjectPropertyName")
private var _CreditScore: ImageVector? = null
