package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Flashlight20: ImageVector
    get() {
        if (_Flashlight20 != null) {
            return _Flashlight20!!
        }
        _Flashlight20 = ImageVector.Builder(
            name = "Flashlight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.46f, 1.67f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(0.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.83f)
                close()
                moveToRelative(3.4f, 1.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.71f, -0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.5f, -1.5f)
                close()
                moveToRelative(-10f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.71f, -0.7f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(1f, -1f)
                close()
                moveTo(7f, 5f)
                verticalLineToRelative(3.8f)
                lineToRelative(-4.3f, 4.29f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.82f)
                lineTo(4.1f, 17.3f)
                arcToRelative(2f, 2f, 0f, false, false, 2.82f, 0f)
                lineToRelative(4.3f, -4.3f)
                horizontalLineTo(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.14f)
                lineToRelative(1.44f, -1.44f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -2.82f)
                lineTo(11.41f, 3.2f)
                arcToRelative(2f, 2f, 0f, false, false, -2.82f, 0f)
                lineTo(7.15f, 4.65f)
                arcTo(0.5f, 0.5f, 0f, false, false, 7f, 5f)
                close()
                moveTo(9.3f, 3.9f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineTo(16.1f, 9.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-1.1f, 1.08f)
                lineTo(8.22f, 5f)
                lineToRelative(1.08f, -1.08f)
                close()
                moveTo(8f, 6.21f)
                lineTo(13.8f, 12f)
                horizontalLineToRelative(-2.6f)
                lineTo(8f, 8.8f)
                verticalLineTo(6.2f)
                close()
                moveToRelative(-0.5f, 3.5f)
                lineToRelative(2.8f, 2.79f)
                lineToRelative(-4.1f, 4.09f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineTo(3.4f, 15.2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                lineTo(7.5f, 9.71f)
                close()
                moveToRelative(10f, -4.17f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(0.83f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-0.83f)
                close()
            }
        }.build()
        return _Flashlight20!!
    }

@Suppress("ObjectPropertyName")
private var _Flashlight20: ImageVector? = null
