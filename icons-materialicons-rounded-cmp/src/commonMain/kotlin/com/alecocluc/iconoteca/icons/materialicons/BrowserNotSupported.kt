package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.BrowserNotSupported: ImageVector
    get() {
        if (_BrowserNotSupported != null) {
            return _BrowserNotSupported!!
        }
        _BrowserNotSupported = ImageVector.Builder(
            name = "BrowserNotSupported",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 6f)
                verticalLineToRelative(10.5f)
                lineToRelative(1.95f, 1.95f)
                curveToRelative(0.03f, -0.15f, 0.05f, -0.3f, 0.05f, -0.45f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(6.5f)
                lineToRelative(2f, 2f)
                horizontalLineTo(19f)
                close()
                moveTo(3.86f, 3.95f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -1.27f, 0f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 0f, 1.27f)
                lineToRelative(0.41f, 0.42f)
                verticalLineTo(18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12.36f)
                lineToRelative(1.42f, 1.42f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 1.27f, 0f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 0f, -1.27f)
                lineTo(3.86f, 3.95f)
                close()
                moveTo(5f, 18f)
                verticalLineTo(7.64f)
                lineTo(15.36f, 18f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _BrowserNotSupported!!
    }

@Suppress("ObjectPropertyName")
private var _BrowserNotSupported: ImageVector? = null
