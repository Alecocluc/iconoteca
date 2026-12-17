package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cookies32: ImageVector
    get() {
        if (_Cookies32 != null) {
            return _Cookies32!!
        }
        _Cookies32 = ImageVector.Builder(
            name = "Cookies32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 16f)
                arcTo(14f, 14f, 0f, false, true, 18.6f, 2.24f)
                arcToRelative(1f, 1f, 0f, false, true, 0.5f, 1.71f)
                arcToRelative(3.49f, 3.49f, 0f, false, false, 2.03f, 6.03f)
                arcToRelative(1f, 1f, 0f, false, true, 0.9f, 1.11f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 6.13f, 2.7f)
                arcToRelative(1f, 1f, 0f, false, true, 1.74f, 0.53f)
                arcTo(14f, 14f, 0f, true, true, 2f, 16f)
                close()
                moveTo(16f, 4f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12.4f)
                arcTo(5.5f, 5.5f, 0f, false, true, 20f, 11.8f)
                arcTo(5.5f, 5.5f, 0f, false, true, 16.59f, 4f)
                lineTo(16f, 4f)
                close()
                moveToRelative(1.5f, 12f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveTo(11f, 22.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveTo(10.5f, 12f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveTo(20f, 24.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
            }
        }.build()
        return _Cookies32!!
    }

@Suppress("ObjectPropertyName")
private var _Cookies32: ImageVector? = null
