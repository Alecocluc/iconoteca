package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AppShortcut: ImageVector
    get() {
        if (_AppShortcut != null) {
            return _AppShortcut!!
        }
        _AppShortcut = ImageVector.Builder(
            name = "AppShortcut",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 18f)
                horizontalLineTo(7f)
                verticalLineTo(6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(7f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(3.38f, -8.38f)
                lineToRelative(0.4f, 0.87f)
                curveToRelative(0.09f, 0.2f, 0.37f, 0.2f, 0.46f, 0f)
                lineToRelative(0.4f, -0.87f)
                lineToRelative(0.87f, -0.4f)
                curveToRelative(0.2f, -0.09f, 0.2f, -0.37f, 0f, -0.46f)
                lineToRelative(-0.87f, -0.4f)
                lineToRelative(-0.4f, -0.87f)
                curveToRelative(-0.09f, -0.2f, -0.37f, -0.2f, -0.46f, 0f)
                lineToRelative(-0.4f, 0.87f)
                lineToRelative(-0.87f, 0.4f)
                curveToRelative(-0.2f, 0.09f, -0.2f, 0.37f, 0f, 0.46f)
                lineToRelative(0.87f, 0.4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.54f, 9f)
                lineToRelative(-0.79f, 1.75f)
                lineToRelative(-1.75f, 0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.91f)
                lineToRelative(1.75f, 0.79f)
                lineToRelative(0.79f, 1.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.91f, 0f)
                lineToRelative(0.79f, -1.75f)
                lineToRelative(1.76f, -0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.91f)
                lineToRelative(-1.75f, -0.79f)
                lineTo(16.46f, 9f)
                arcToRelative(0.508f, 0.508f, 0f, false, false, -0.92f, 0f)
                close()
                moveToRelative(5.23f, 4.5f)
                lineToRelative(-0.4f, 0.87f)
                lineToRelative(-0.87f, 0.4f)
                curveToRelative(-0.2f, 0.09f, -0.2f, 0.37f, 0f, 0.46f)
                lineToRelative(0.87f, 0.4f)
                lineToRelative(0.4f, 0.87f)
                curveToRelative(0.09f, 0.2f, 0.37f, 0.2f, 0.46f, 0f)
                lineToRelative(0.4f, -0.87f)
                lineToRelative(0.87f, -0.4f)
                curveToRelative(0.2f, -0.09f, 0.2f, -0.37f, 0f, -0.46f)
                lineToRelative(-0.87f, -0.4f)
                lineToRelative(-0.4f, -0.87f)
                arcToRelative(0.257f, 0.257f, 0f, false, false, -0.46f, 0f)
                close()
            }
        }.build()
        return _AppShortcut!!
    }

@Suppress("ObjectPropertyName")
private var _AppShortcut: ImageVector? = null
