package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WifiWarning20: ImageVector
    get() {
        if (_WifiWarning20 != null) {
            return _WifiWarning20!!
        }
        _WifiWarning20 = ImageVector.Builder(
            name = "WifiWarning20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.73f, 7.56f)
                curveToRelative(0.4f, 0.4f, 0.78f, 0.87f, 1.11f, 1.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.23f, 0.85f)
                arcToRelative(7.97f, 7.97f, 0f, false, false, -13.14f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.23f, -0.86f)
                arcToRelative(9.47f, 9.47f, 0f, false, true, 14.5f, -1.34f)
                close()
                moveTo(5.48f, 9.46f)
                arcToRelative(6.44f, 6.44f, 0f, false, true, 8.65f, -0.43f)
                curveToRelative(-0.52f, 0.1f, -1f, 0.4f, -1.31f, 0.9f)
                arcToRelative(4.94f, 4.94f, 0f, false, false, -7.2f, 1.84f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.33f, -0.67f)
                curveToRelative(0.3f, -0.61f, 0.7f, -1.16f, 1.19f, -1.65f)
                close()
                moveToRelative(4.3f, 6.51f)
                lineToRelative(1.08f, -2.15f)
                arcToRelative(1.24f, 1.24f, 0f, true, false, -1.08f, 2.15f)
                close()
                moveToRelative(1.7f, -3.4f)
                lineToRelative(0.68f, -1.35f)
                arcToRelative(4.13f, 4.13f, 0f, false, false, -5.9f, 1.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.37f, 0.6f)
                curveToRelative(0.13f, -0.32f, 0.32f, -0.6f, 0.54f, -0.82f)
                curveToRelative(0.9f, -0.9f, 2.3f, -1.01f, 3.31f, -0.33f)
                close()
                moveToRelative(2.12f, -2.02f)
                lineToRelative(-3.5f, 7f)
                arcTo(1f, 1f, 0f, false, false, 11f, 19f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 0.9f, -1.45f)
                lineToRelative(-3.5f, -7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.8f, 0f)
                close()
                moveTo(15f, 12.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                close()
                moveToRelative(-0.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
            }
        }.build()
        return _WifiWarning20!!
    }

@Suppress("ObjectPropertyName")
private var _WifiWarning20: ImageVector? = null
