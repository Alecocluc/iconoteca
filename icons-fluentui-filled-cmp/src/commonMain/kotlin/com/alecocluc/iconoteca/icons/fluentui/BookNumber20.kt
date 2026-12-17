package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookNumber20: ImageVector
    get() {
        if (_BookNumber20 != null) {
            return _BookNumber20!!
        }
        _BookNumber20 = ImageVector.Builder(
            name = "BookNumber20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.61f, 8f)
                horizontalLineToRelative(0.98f)
                lineToRelative(-0.2f, 1f)
                horizontalLineToRelative(-0.98f)
                lineToRelative(0.2f, -1f)
                close()
                moveTo(6f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(5.6f, 3.51f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, 0.59f)
                lineToRelative(-0.19f, 0.9f)
                horizontalLineToRelative(0.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1.14f)
                lineToRelative(-0.2f, 1f)
                horizontalLineToRelative(1.1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-1.3f)
                lineTo(11f, 11.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.98f, -0.2f)
                lineToRelative(0.18f, -0.9f)
                horizontalLineToRelative(-0.98f)
                lineToRelative(-0.22f, 1.1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.98f, -0.2f)
                lineToRelative(0.18f, -0.9f)
                horizontalLineToRelative(-0.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(8.4f)
                lineToRelative(0.2f, -1f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.29f)
                lineToRelative(0.22f, -1.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.98f, 0.2f)
                lineToRelative(-0.18f, 0.9f)
                horizontalLineToRelative(0.98f)
                lineToRelative(0.22f, -1.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.59f, -0.39f)
                close()
            }
        }.build()
        return _BookNumber20!!
    }

@Suppress("ObjectPropertyName")
private var _BookNumber20: ImageVector? = null
