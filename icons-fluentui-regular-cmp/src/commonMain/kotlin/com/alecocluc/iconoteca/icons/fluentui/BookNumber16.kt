package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookNumber16: ImageVector
    get() {
        if (_BookNumber16 != null) {
            return _BookNumber16!!
        }
        _BookNumber16 = ImageVector.Builder(
            name = "BookNumber16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 5.5f)
                curveToRelative(0f, 0.27f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(0.6f)
                lineToRelative(-0.22f, 1f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.66f)
                lineToRelative(-0.14f, 0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.97f, 0.21f)
                lineTo(7.2f, 8f)
                horizontalLineToRelative(0.96f)
                lineToRelative(-0.14f, 0.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.97f, 0.22f)
                lineToRelative(0.2f, -0.86f)
                horizontalLineTo(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.6f)
                lineToRelative(0.22f, -1f)
                horizontalLineToRelative(0.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.65f)
                lineToRelative(0.14f, -0.64f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9f, 4.14f)
                lineTo(8.82f, 5f)
                horizontalLineToRelative(-0.97f)
                lineToRelative(0.14f, -0.64f)
                arcTo(0.5f, 0.5f, 0f, false, false, 7f, 4.14f)
                lineTo(6.82f, 5f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
                moveTo(8.37f, 7f)
                horizontalLineTo(7.4f)
                lineToRelative(0.23f, -1f)
                horizontalLineToRelative(0.97f)
                lineToRelative(-0.23f, 1f)
                close()
                moveTo(5f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveTo(4f, 3f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(8f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
            }
        }.build()
        return _BookNumber16!!
    }

@Suppress("ObjectPropertyName")
private var _BookNumber16: ImageVector? = null
