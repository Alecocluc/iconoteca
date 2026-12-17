package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.BrowserNotSupported: ImageVector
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
                moveTo(3.22f, 3.32f)
                lineTo(1.95f, 4.59f)
                lineTo(3f, 5.64f)
                verticalLineTo(18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12.36f)
                lineToRelative(2.06f, 2.06f)
                lineToRelative(1.27f, -1.27f)
                lineTo(3.22f, 3.32f)
                close()
                moveTo(15f, 18f)
                horizontalLineTo(5f)
                verticalLineTo(7.64f)
                lineTo(15.36f, 18f)
                horizontalLineTo(15f)
                close()
            }
        }.build()
        return _BrowserNotSupported!!
    }

@Suppress("ObjectPropertyName")
private var _BrowserNotSupported: ImageVector? = null
