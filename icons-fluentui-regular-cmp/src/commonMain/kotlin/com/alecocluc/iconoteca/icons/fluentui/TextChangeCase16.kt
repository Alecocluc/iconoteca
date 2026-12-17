package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextChangeCase16: ImageVector
    get() {
        if (_TextChangeCase16 != null) {
            return _TextChangeCase16!!
        }
        _TextChangeCase16 = ImageVector.Builder(
            name = "TextChangeCase16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 2.5f)
                curveToRelative(0.21f, 0f, 0.4f, 0.13f, 0.47f, 0.33f)
                lineToRelative(3.5f, 9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, 0.34f)
                lineTo(13.05f, 10f)
                horizontalLineToRelative(-4.1f)
                lineToRelative(-0.98f, 2.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, -0.34f)
                lineToRelative(3.5f, -9.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 11f, 2.5f)
                close()
                moveToRelative(0f, 1.95f)
                lineTo(9.32f, 9f)
                horizontalLineToRelative(3.36f)
                lineTo(11f, 4.45f)
                close()
                moveTo(6f, 8.7f)
                verticalLineToRelative(3.81f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.43f, 0.49f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.43f)
                verticalLineToRelative(-0.14f)
                curveToRelative(-0.66f, 0.38f, -1.27f, 0.57f, -1.83f, 0.57f)
                arcTo(2.09f, 2.09f, 0f, false, true, 1f, 10.83f)
                curveToRelative(0f, -1.15f, 0.8f, -2f, 2.1f, -2.16f)
                arcToRelative(5.02f, 5.02f, 0f, false, true, 1.9f, 0.14f)
                curveToRelative(0f, -0.74f, -0.37f, -1.1f, -1.2f, -1.14f)
                curveToRelative(-0.63f, -0.04f, -1.08f, 0.05f, -1.35f, 0.24f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.57f, -0.82f)
                curveToRelative(0.44f, -0.3f, 1.03f, -0.44f, 1.79f, -0.43f)
                horizontalLineToRelative(0.19f)
                curveToRelative(1.3f, 0.07f, 2.08f, 0.83f, 2.14f, 2.04f)
                close()
                moveTo(4.8f, 9.82f)
                arcToRelative(4.04f, 4.04f, 0f, false, false, -1.57f, -0.13f)
                curveToRelative(-0.82f, 0.1f, -1.23f, 0.53f, -1.23f, 1.17f)
                curveToRelative(0f, 0.73f, 0.47f, 1.16f, 1.17f, 1.16f)
                arcToRelative(3.2f, 3.2f, 0f, false, false, 1.66f, -0.64f)
                lineToRelative(0.17f, -0.11f)
                verticalLineToRelative(-1.4f)
                lineToRelative(-0.2f, -0.05f)
                close()
            }
        }.build()
        return _TextChangeCase16!!
    }

@Suppress("ObjectPropertyName")
private var _TextChangeCase16: ImageVector? = null
