package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TabDesktopCopy20: ImageVector
    get() {
        if (_TabDesktopCopy20 != null) {
            return _TabDesktopCopy20!!
        }
        _TabDesktopCopy20 = ImageVector.Builder(
            name = "TabDesktopCopy20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 4.5f)
                verticalLineToRelative(8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 15f)
                horizontalLineToRelative(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 2f)
                horizontalLineToRelative(-8f)
                close()
                moveTo(17f, 4.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(-6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(3f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
                moveToRelative(-8f, 0f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-8f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 12.5f)
                verticalLineToRelative(-8f)
                curveTo(6f, 3.67f, 6.67f, 3f, 7.5f, 3f)
                horizontalLineTo(9f)
                verticalLineToRelative(1.5f)
                close()
                moveTo(12.5f, 18f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.45f, -2f)
                horizontalLineToRelative(-1.04f)
                curveToRelative(-0.2f, 0.58f, -0.76f, 1f, -1.41f, 1f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(7.5f)
                curveToRelative(0f, -0.65f, 0.42f, -1.2f, 1f, -1.41f)
                verticalLineTo(5.05f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 7.5f)
                verticalLineTo(14f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(6.5f)
                close()
            }
        }.build()
        return _TabDesktopCopy20!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopCopy20: ImageVector? = null
