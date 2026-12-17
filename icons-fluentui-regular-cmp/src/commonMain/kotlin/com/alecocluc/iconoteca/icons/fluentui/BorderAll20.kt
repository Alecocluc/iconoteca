package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BorderAll20: ImageVector
    get() {
        if (_BorderAll20 != null) {
            return _BorderAll20!!
        }
        _BorderAll20 = ImageVector.Builder(
            name = "BorderAll20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                close()
                moveToRelative(3f, -2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(5.5f)
                verticalLineTo(4f)
                horizontalLineTo(6f)
                close()
                moveToRelative(4.5f, 0f)
                verticalLineToRelative(5.5f)
                horizontalLineTo(16f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(5.5f, 6.5f)
                horizontalLineToRelative(-5.5f)
                verticalLineTo(16f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-3.5f)
                close()
                moveTo(9.5f, 16f)
                verticalLineToRelative(-5.5f)
                horizontalLineTo(4f)
                verticalLineTo(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(3.5f)
                close()
            }
        }.build()
        return _BorderAll20!!
    }

@Suppress("ObjectPropertyName")
private var _BorderAll20: ImageVector? = null
