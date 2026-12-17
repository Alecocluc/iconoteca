package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.CreditCardOff: ImageVector
    get() {
        if (_CreditCardOff != null) {
            return _CreditCardOff!!
        }
        _CreditCardOff = ImageVector.Builder(
            name = "CreditCardOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.83f, 4f)
                horizontalLineTo(22f)
                verticalLineToRelative(15.17f)
                lineTo(14.83f, 12f)
                horizontalLineTo(20f)
                verticalLineTo(8f)
                horizontalLineToRelative(-9.17f)
                lineToRelative(-4f, -4f)
                close()
                moveToRelative(13.66f, 19.31f)
                lineTo(17.17f, 20f)
                horizontalLineTo(2f)
                verticalLineTo(4.83f)
                lineTo(0.69f, 3.51f)
                lineTo(2.1f, 2.1f)
                lineToRelative(19.8f, 19.8f)
                lineToRelative(-1.41f, 1.41f)
                close()
                moveTo(9.17f, 12f)
                lineToRelative(-4f, -4f)
                horizontalLineTo(4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(5.17f)
                close()
            }
        }.build()
        return _CreditCardOff!!
    }

@Suppress("ObjectPropertyName")
private var _CreditCardOff: ImageVector? = null
