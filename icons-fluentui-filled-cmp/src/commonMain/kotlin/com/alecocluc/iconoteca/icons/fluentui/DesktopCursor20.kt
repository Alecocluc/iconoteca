package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DesktopCursor20: ImageVector
    get() {
        if (_DesktopCursor20 != null) {
            return _DesktopCursor20!!
        }
        _DesktopCursor20 = ImageVector.Builder(
            name = "DesktopCursor20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 2f)
                curveTo(2.67f, 2f, 2f, 2.67f, 2f, 3.5f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(2f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(11f)
                verticalLineToRelative(-1f)
                horizontalLineTo(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.56f, -1.07f)
                lineToRelative(4.4f, 4.37f)
                curveToRelative(0.03f, -0.1f, 0.04f, -0.2f, 0.04f, -0.3f)
                verticalLineToRelative(-10f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-13f)
                close()
                moveToRelative(9.36f, 8.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.86f, 0.36f)
                verticalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.9f, 0.3f)
                lineToRelative(2f, -2.65f)
                lineToRelative(3.5f, 0.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, -0.84f)
                lineToRelative(-6f, -5.95f)
                close()
            }
        }.build()
        return _DesktopCursor20!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopCursor20: ImageVector? = null
