package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WifiWarning20: ImageVector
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
                moveTo(16.83f, 7.38f)
                curveToRelative(0.41f, 0.41f, 0.8f, 0.88f, 1.14f, 1.37f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.83f, 0.57f)
                arcToRelative(8.61f, 8.61f, 0f, false, false, -14.2f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.82f, -0.58f)
                arcToRelative(9.61f, 9.61f, 0f, false, true, 14.71f, -1.36f)
                close()
                moveTo(5.48f, 9.36f)
                arcToRelative(6.45f, 6.45f, 0f, false, true, 8.75f, -0.34f)
                curveToRelative(-0.37f, 0.05f, -0.73f, 0.2f, -1.03f, 0.46f)
                arcToRelative(5.45f, 5.45f, 0f, false, false, -8.03f, 1.97f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.89f, -0.45f)
                curveToRelative(0.3f, -0.6f, 0.7f, -1.15f, 1.2f, -1.64f)
                close()
                moveToRelative(4.3f, 6.62f)
                lineToRelative(1.12f, -2.25f)
                arcToRelative(1.3f, 1.3f, 0f, true, false, -1.12f, 2.25f)
                close()
                moveToRelative(1.9f, -3.82f)
                lineToRelative(0.46f, -0.9f)
                arcToRelative(4.03f, 4.03f, 0f, false, false, -5.8f, 1.84f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.92f, 0.4f)
                arcToRelative(3.03f, 3.03f, 0f, false, true, 4.43f, -1.34f)
                close()
                moveToRelative(1.92f, -1.6f)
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
