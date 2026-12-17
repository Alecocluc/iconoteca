package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ViewDesktopMobile24: ImageVector
    get() {
        if (_ViewDesktopMobile24 != null) {
            return _ViewDesktopMobile24!!
        }
        _ViewDesktopMobile24 = ImageVector.Builder(
            name = "ViewDesktopMobile24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.75f, 2f)
                curveTo(16.99f, 2f, 18f, 3f, 18f, 4.25f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-7.5f)
                curveTo(7.01f, 22f, 6f, 21f, 6f, 19.75f)
                verticalLineTo(4.25f)
                curveTo(6f, 3.01f, 7f, 2f, 8.25f, 2f)
                horizontalLineToRelative(7.5f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveToRelative(-2.5f, 14f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.5f)
                close()
                moveTo(14.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.4f)
                verticalLineToRelative(6.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.41f, 0.5f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.4f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.41f, -0.5f)
                horizontalLineToRelative(5.09f)
                close()
                moveToRelative(0f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.41f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.41f, 0.5f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.4f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.41f, -0.5f)
                horizontalLineToRelative(5.09f)
                close()
            }
        }.build()
        return _ViewDesktopMobile24!!
    }

@Suppress("ObjectPropertyName")
private var _ViewDesktopMobile24: ImageVector? = null
