package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DesktopCursor28: ImageVector
    get() {
        if (_DesktopCursor28 != null) {
            return _DesktopCursor28!!
        }
        _DesktopCursor28 = ImageVector.Builder(
            name = "DesktopCursor28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.75f, 3f)
                curveTo(24.99f, 3f, 26f, 4f, 26f, 5.25f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.67f, -0.3f, 1.27f, -0.76f, 1.69f)
                lineToRelative(-6.18f, -6.86f)
                arcTo(1.75f, 1.75f, 0f, false, false, 16f, 14.75f)
                verticalLineTo(21f)
                horizontalLineTo(11.5f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(16f)
                verticalLineTo(25f)
                horizontalLineTo(8.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(10f)
                verticalLineTo(21f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 21f, 2f, 20f, 2f, 18.75f)
                verticalLineTo(5.25f)
                curveTo(2f, 4.01f, 3f, 3f, 4.25f, 3f)
                horizontalLineToRelative(19.5f)
                close()
                moveToRelative(-6.26f, 11.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.82f, 0.2f)
                lineToRelative(7.7f, 8.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.73f, 1.23f)
                lineToRelative(-4.39f, -1.09f)
                lineToRelative(-2.52f, 3.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.37f, -0.42f)
                verticalLineToRelative(-11.5f)
                curveToRelative(0f, -0.31f, 0.2f, -0.59f, 0.49f, -0.7f)
                close()
            }
        }.build()
        return _DesktopCursor28!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopCursor28: ImageVector? = null
