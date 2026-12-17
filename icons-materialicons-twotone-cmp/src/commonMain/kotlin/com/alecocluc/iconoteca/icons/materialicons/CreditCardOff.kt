package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.CreditCardOff: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(20f, 17.17f)
                verticalLineTo(12f)
                horizontalLineToRelative(-5.17f)
                lineTo(20f, 17.17f)
                close()
                moveTo(10.83f, 8f)
                horizontalLineTo(20f)
                verticalLineTo(6f)
                horizontalLineTo(8.83f)
                lineToRelative(2f, 2f)
                close()
                moveTo(4f, 6.83f)
                verticalLineTo(8f)
                horizontalLineToRelative(1.17f)
                lineTo(4f, 6.83f)
                close()
                moveTo(15.17f, 18f)
                lineToRelative(-6f, -6f)
                horizontalLineTo(4f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(11.17f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.83f, 4f)
                horizontalLineTo(20f)
                curveToRelative(1.11f, 0f, 2f, 0.89f, 2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 0.34f, -0.08f, 0.66f, -0.23f, 0.94f)
                lineTo(20f, 17.17f)
                verticalLineTo(12f)
                horizontalLineToRelative(-5.17f)
                lineToRelative(-4f, -4f)
                horizontalLineTo(20f)
                verticalLineTo(6f)
                horizontalLineTo(8.83f)
                lineToRelative(-2f, -2f)
                close()
                moveToRelative(13.66f, 19.31f)
                lineTo(17.17f, 20f)
                horizontalLineTo(4f)
                curveToRelative(-1.11f, 0f, -2f, -0.89f, -2f, -2f)
                lineToRelative(0.01f, -12f)
                curveToRelative(0f, -0.34f, 0.08f, -0.66f, 0.23f, -0.93f)
                lineTo(0.69f, 3.51f)
                lineTo(2.1f, 2.1f)
                lineToRelative(19.8f, 19.8f)
                lineToRelative(-1.41f, 1.41f)
                close()
                moveTo(4f, 6.83f)
                verticalLineTo(8f)
                horizontalLineToRelative(1.17f)
                lineTo(4f, 6.83f)
                close()
                moveTo(15.17f, 18f)
                lineToRelative(-6f, -6f)
                horizontalLineTo(4f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(11.17f)
                close()
            }
        }.build()
        return _CreditCardOff!!
    }

@Suppress("ObjectPropertyName")
private var _CreditCardOff: ImageVector? = null
