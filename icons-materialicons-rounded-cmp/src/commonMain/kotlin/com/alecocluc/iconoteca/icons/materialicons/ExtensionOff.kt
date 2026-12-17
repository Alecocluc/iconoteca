package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ExtensionOff: ImageVector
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
                moveTo(20.49f, 21.9f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                lineToRelative(-0.92f, -0.92f)
                curveToRelative(-0.06f, 0f, -0.11f, 0.02f, -0.16f, 0.02f)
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
                lineToRelative(-0.93f, -0.93f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(16.97f, 16.97f)
                curveToRelative(0.4f, 0.39f, 0.4f, 1.02f, 0.01f, 1.41f)
                close()
                moveTo(20f, 17.17f)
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
