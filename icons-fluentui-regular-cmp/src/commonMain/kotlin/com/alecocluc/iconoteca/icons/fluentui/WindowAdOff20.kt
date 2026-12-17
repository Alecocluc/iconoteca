package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowAdOff20: ImageVector
    get() {
        if (_WindowAdOff20 != null) {
            return _WindowAdOff20!!
        }
        _WindowAdOff20 = ImageVector.Builder(
            name = "WindowAdOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(2.85f, 2.15f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.27f, -1.27f)
                curveToRelative(-0.4f, 0.27f, -0.87f, 0.42f, -1.38f, 0.42f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.51f, 0.15f, -0.98f, 0.41f, -1.38f)
                lineTo(2.15f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                close()
                moveToRelative(12.3f, 13.7f)
                lineTo(10f, 10.71f)
                verticalLineToRelative(1.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1.8f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(4f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.23f, 0f, 0.45f, -0.05f, 0.65f, -0.15f)
                close()
                moveTo(5.29f, 6f)
                lineTo(4.14f, 4.85f)
                curveToRelative(-0.09f, 0.2f, -0.14f, 0.42f, -0.14f, 0.65f)
                verticalLineTo(6f)
                horizontalLineToRelative(1.3f)
                close()
                moveToRelative(3f, 3f)
                horizontalLineTo(6f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineTo(9.7f)
                lineTo(8.3f, 9f)
                close()
                moveTo(16f, 6f)
                horizontalLineTo(8.13f)
                lineToRelative(1f, 1f)
                horizontalLineTo(16f)
                verticalLineToRelative(6.88f)
                lineToRelative(0.97f, 0.97f)
                curveToRelative(0.02f, -0.11f, 0.03f, -0.23f, 0.03f, -0.35f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                curveToRelative(-0.12f, 0f, -0.24f, 0f, -0.35f, 0.02f)
                lineToRelative(0.97f, 0.98f)
                horizontalLineToRelative(8.38f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _WindowAdOff20!!
    }

@Suppress("ObjectPropertyName")
private var _WindowAdOff20: ImageVector? = null
