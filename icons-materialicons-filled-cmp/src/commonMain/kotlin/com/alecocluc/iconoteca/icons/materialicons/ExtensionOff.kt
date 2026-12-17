package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.ExtensionOff: ImageVector
    get() {
        if (_ExtensionOff != null) {
            return _ExtensionOff!!
        }
        _ExtensionOff = ImageVector.Builder(
            name = "ExtensionOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19.78f, 22.61f)
                lineToRelative(-1.63f, -1.63f)
                curveToRelative(-0.05f, 0f, -0.1f, 0.02f, -0.15f, 0.02f)
                horizontalLineToRelative(-3.8f)
                curveToRelative(0f, -2.71f, -2.16f, -3f, -2.7f, -3f)
                reflectiveCurveToRelative(-2.7f, 0.29f, -2.7f, 3f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineToRelative(-3.8f)
                curveToRelative(2.71f, 0f, 3f, -2.16f, 3f, -2.7f)
                reflectiveCurveToRelative(-0.3f, -2.7f, -2.99f, -2.7f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.05f, 0.02f, -0.09f, 0.02f, -0.14f)
                lineTo(1.39f, 4.22f)
                lineTo(2.8f, 2.81f)
                lineToRelative(18.38f, 18.38f)
                lineToRelative(-1.4f, 1.42f)
                close()
                moveToRelative(0.22f, -5.44f)
                verticalLineTo(15f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                horizontalLineTo(6.83f)
                lineTo(20f, 17.17f)
                close()
            }
        }.build()
        return _ExtensionOff!!
    }

@Suppress("ObjectPropertyName")
private var _ExtensionOff: ImageVector? = null
