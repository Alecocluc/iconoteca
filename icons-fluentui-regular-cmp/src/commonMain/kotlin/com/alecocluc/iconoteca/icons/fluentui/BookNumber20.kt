package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookNumber20: ImageVector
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
                moveTo(7f, 7.5f)
                curveToRelative(0f, -0.27f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1.29f)
                lineToRelative(0.22f, -1.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.98f, 0.2f)
                lineToRelative(-0.18f, 0.9f)
                horizontalLineToRelative(0.98f)
                lineToRelative(0.22f, -1.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.98f, 0.2f)
                lineToRelative(-0.18f, 0.9f)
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
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(10.4f, 9f)
                lineToRelative(0.2f, -1f)
                horizontalLineTo(9.6f)
                lineToRelative(-0.2f, 1f)
                horizontalLineToRelative(0.98f)
                close()
                moveTo(6f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveTo(5f, 15f)
                horizontalLineToRelative(10f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(11f)
                close()
            }
        }.build()
        return _BookNumber20!!
    }

@Suppress("ObjectPropertyName")
private var _BookNumber20: ImageVector? = null
