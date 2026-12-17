package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TabDesktopSearch24: ImageVector
    get() {
        if (_TabDesktopSearch24 != null) {
            return _TabDesktopSearch24!!
        }
        _TabDesktopSearch24 = ImageVector.Builder(
            name = "TabDesktopSearch24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 3f)
                horizontalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 21f, 5.75f)
                verticalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18.25f, 21f)
                horizontalLineToRelative(-4.27f)
                curveToRelative(-0.05f, -0.36f, -0.21f, -0.7f, -0.5f, -0.99f)
                lineToRelative(-0.5f, -0.51f)
                horizontalLineToRelative(5.27f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(-6.25f)
                curveTo(12.01f, 8f, 11f, 7f, 11f, 5.75f)
                verticalLineTo(4.5f)
                horizontalLineTo(5.75f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(4.62f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1.5f, 0.89f)
                verticalLineTo(5.75f)
                close()
                moveToRelative(10.25f, 0.75f)
                horizontalLineToRelative(6.25f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(12.5f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                close()
                moveTo(6.5f, 20f)
                curveToRelative(0.97f, 0f, 1.87f, -0.3f, 2.6f, -0.83f)
                lineToRelative(2.62f, 2.61f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-2.61f, -2.61f)
                arcTo(4.5f, 4.5f, 0f, true, false, 6.5f, 20f)
                close()
                moveToRelative(0f, -1.5f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 6f)
                close()
            }
        }.build()
        return _TabDesktopSearch24!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopSearch24: ImageVector? = null
