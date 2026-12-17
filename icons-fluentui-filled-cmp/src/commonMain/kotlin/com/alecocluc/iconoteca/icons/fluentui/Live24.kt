package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Live24: ImageVector
    get() {
        if (_Live24 != null) {
            return _Live24!!
        }
        _Live24 = ImageVector.Builder(
            name = "Live24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.93f, 4.93f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, 1.41f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 1.41f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -14.14f)
                close()
                moveToRelative(12.73f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, 14.14f)
                arcToRelative(1f, 1f, 0f, false, true, -1.41f, -1.41f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -11.32f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.41f)
                close()
                moveToRelative(-9.9f, 2.83f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, 1.41f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 5.66f)
                arcToRelative(1f, 1f, 0f, false, true, -1.41f, 1.41f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -8.48f)
                close()
                moveToRelative(7.07f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                arcToRelative(1f, 1f, 0f, false, true, -1.41f, -1.41f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -5.66f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.41f)
                close()
                moveTo(12f, 10.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
            }
        }.build()
        return _Live24!!
    }

@Suppress("ObjectPropertyName")
private var _Live24: ImageVector? = null
