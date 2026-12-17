package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.CreditCardOff: ImageVector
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
                moveTo(21.9f, 21.9f)
                lineTo(2.1f, 2.1f)
                lineTo(0.69f, 3.51f)
                lineToRelative(1.55f, 1.55f)
                curveToRelative(-0.15f, 0.28f, -0.23f, 0.6f, -0.23f, 0.94f)
                lineTo(2f, 18f)
                curveToRelative(0f, 1.11f, 0.89f, 2f, 2f, 2f)
                horizontalLineToRelative(13.17f)
                lineToRelative(3.31f, 3.31f)
                lineToRelative(1.42f, -1.41f)
                close()
                moveTo(4f, 12f)
                verticalLineTo(8f)
                horizontalLineToRelative(1.17f)
                lineToRelative(4f, 4f)
                horizontalLineTo(4f)
                close()
                moveToRelative(2.83f, -8f)
                horizontalLineTo(20f)
                curveToRelative(1.11f, 0f, 2f, 0.89f, 2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 0.34f, -0.08f, 0.66f, -0.23f, 0.94f)
                lineTo(14.83f, 12f)
                horizontalLineTo(20f)
                verticalLineTo(8f)
                horizontalLineToRelative(-9.17f)
                lineToRelative(-4f, -4f)
                close()
            }
        }.build()
        return _CreditCardOff!!
    }

@Suppress("ObjectPropertyName")
private var _CreditCardOff: ImageVector? = null
