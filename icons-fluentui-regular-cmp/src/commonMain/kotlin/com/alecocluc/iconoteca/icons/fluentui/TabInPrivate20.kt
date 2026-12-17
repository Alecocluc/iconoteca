package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TabInPrivate20: ImageVector
    get() {
        if (_TabInPrivate20 != null) {
            return _TabInPrivate20!!
        }
        _TabInPrivate20 = ImageVector.Builder(
            name = "TabInPrivate20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                close()
                moveTo(4f, 5.5f)
                verticalLineToRelative(1.8f)
                lineTo(7.3f, 4f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 4f, 4f, 4.67f, 4f, 5.5f)
                close()
                moveToRelative(0f, 3.2f)
                verticalLineToRelative(2.6f)
                lineTo(11.3f, 4f)
                horizontalLineTo(8.7f)
                lineTo(4f, 8.7f)
                close()
                moveTo(12.7f, 4f)
                lineTo(4f, 12.7f)
                verticalLineToRelative(1.8f)
                curveToRelative(0f, 0.23f, 0.05f, 0.45f, 0.15f, 0.65f)
                lineToRelative(11f, -11f)
                arcTo(1.5f, 1.5f, 0f, false, false, 14.5f, 4f)
                horizontalLineToRelative(-1.8f)
                close()
                moveToRelative(3.15f, 0.85f)
                lineToRelative(-11f, 11f)
                curveToRelative(0.2f, 0.1f, 0.42f, 0.15f, 0.65f, 0.15f)
                horizontalLineToRelative(1.8f)
                lineTo(16f, 7.3f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.23f, -0.05f, -0.45f, -0.15f, -0.65f)
                close()
                moveTo(16f, 8.71f)
                lineTo(8.7f, 16f)
                horizontalLineToRelative(2.6f)
                lineToRelative(4.7f, -4.7f)
                verticalLineTo(8.7f)
                close()
                moveToRelative(0f, 4f)
                lineTo(12.7f, 16f)
                horizontalLineToRelative(1.8f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-1.8f)
                close()
            }
        }.build()
        return _TabInPrivate20!!
    }

@Suppress("ObjectPropertyName")
private var _TabInPrivate20: ImageVector? = null
