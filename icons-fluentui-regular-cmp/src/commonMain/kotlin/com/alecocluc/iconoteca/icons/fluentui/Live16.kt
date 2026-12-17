package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Live16: ImageVector
    get() {
        if (_Live16 != null) {
            return _Live16!!
        }
        _Live16 = ImageVector.Builder(
            name = "Live16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.05f, 3.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, -9.9f)
                close()
                moveToRelative(9.2f, 0f)
                curveToRelative(0.19f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, 9.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(4.81f, 4.82f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, 4.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.71f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -6.36f)
                close()
                moveToRelative(5.66f, 0f)
                curveToRelative(0.19f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 6.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -4.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.71f)
                close()
                moveTo(8f, 7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
            }
        }.build()
        return _Live16!!
    }

@Suppress("ObjectPropertyName")
private var _Live16: ImageVector? = null
