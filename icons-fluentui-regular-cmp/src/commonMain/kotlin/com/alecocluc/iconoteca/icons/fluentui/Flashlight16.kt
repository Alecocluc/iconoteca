package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Flashlight16: ImageVector
    get() {
        if (_Flashlight16 != null) {
            return _Flashlight16!!
        }
        _Flashlight16 = ImageVector.Builder(
            name = "Flashlight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(2.85f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(1f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveToRelative(-8f, 8.7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(1f, -1f)
                close()
                moveToRelative(1.71f, -8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 0f)
                lineToRelative(-1.3f, 1.3f)
                arcTo(0.5f, 0.5f, 0f, false, false, 5f, 3.5f)
                verticalLineToRelative(3.8f)
                lineToRelative(-3.65f, 3.64f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.12f)
                lineToRelative(1.59f, 1.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 0f)
                lineTo(8.71f, 11f)
                horizontalLineToRelative(3.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.15f)
                lineToRelative(1.3f, -1.29f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.12f)
                lineTo(8.56f, 1.85f)
                close()
                moveToRelative(-1.41f, 0.71f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(5.59f, 5.59f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-0.94f, 0.94f)
                lineTo(6.2f, 3.5f)
                lineToRelative(0.95f, -0.94f)
                close()
                moveTo(6f, 4.71f)
                lineTo(11.3f, 10f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.35f, 0.15f)
                lineToRelative(-3.8f, 3.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1.59f, -1.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(3.8f, -3.8f)
                arcTo(0.5f, 0.5f, 0f, false, false, 6f, 7.5f)
                verticalLineTo(4.7f)
                close()
                moveToRelative(7.5f, 0.29f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
            }
        }.build()
        return _Flashlight16!!
    }

@Suppress("ObjectPropertyName")
private var _Flashlight16: ImageVector? = null
