package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Premium20: ImageVector
    get() {
        if (_Premium20 != null) {
            return _Premium20!!
        }
        _Premium20 = ImageVector.Builder(
            name = "Premium20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.43f, 0.24f)
                lineToRelative(-3f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.05f, 0.58f)
                lineToRelative(7.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.76f, 0f)
                lineToRelative(7.5f, -9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.05f, -0.58f)
                lineToRelative(-3f, -5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(3.38f, 8f)
                lineToRelative(2.4f, -4f)
                horizontalLineToRelative(1.98f)
                lineToRelative(-1.6f, 4f)
                horizontalLineTo(3.38f)
                close()
                moveToRelative(2.78f, 1f)
                lineToRelative(2.26f, 5.83f)
                lineTo(3.57f, 9f)
                horizontalLineToRelative(2.59f)
                close()
                moveTo(10f, 16.12f)
                lineTo(7.23f, 9f)
                horizontalLineToRelative(5.54f)
                lineTo(10f, 16.12f)
                close()
                moveTo(7.24f, 8f)
                lineToRelative(1.6f, -4f)
                horizontalLineToRelative(2.32f)
                lineToRelative(1.6f, 4f)
                horizontalLineTo(7.24f)
                close()
                moveToRelative(6.6f, 0f)
                lineToRelative(-1.6f, -4f)
                horizontalLineToRelative(1.98f)
                lineToRelative(2.4f, 4f)
                horizontalLineToRelative(-2.78f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineToRelative(2.6f)
                lineToRelative(-4.86f, 5.83f)
                lineTo(13.84f, 9f)
                close()
            }
        }.build()
        return _Premium20!!
    }

@Suppress("ObjectPropertyName")
private var _Premium20: ImageVector? = null
