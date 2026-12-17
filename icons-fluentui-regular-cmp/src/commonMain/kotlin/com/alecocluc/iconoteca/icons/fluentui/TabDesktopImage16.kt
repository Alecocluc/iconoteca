package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TabDesktopImage16: ImageVector
    get() {
        if (_TabDesktopImage16 != null) {
            return _TabDesktopImage16!!
        }
        _TabDesktopImage16 = ImageVector.Builder(
            name = "TabDesktopImage16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(1.34f)
                curveToRelative(0.31f, -0.15f, 0.65f, -0.25f, 1f, -0.3f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(0.5f)
                curveTo(7f, 4.33f, 7.67f, 5f, 8.5f, 5f)
                horizontalLineTo(13f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-1.04f)
                curveToRelative(-0.05f, 0.35f, -0.15f, 0.69f, -0.3f, 1f)
                horizontalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(9f, 2f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(3f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
                moveTo(1f, 8.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 6f)
                horizontalLineToRelative(4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10f, 8.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.5f, -0.15f, 0.98f, -0.41f, 1.38f)
                lineToRelative(-3.03f, -3.03f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 0f)
                lineTo(1.4f, 13.88f)
                curveTo(1.15f, 13.48f, 1f, 13f, 1f, 12.5f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(7f, 0.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
                moveToRelative(-5.88f, 5.84f)
                curveToRelative(0.4f, 0.26f, 0.87f, 0.41f, 1.38f, 0.41f)
                horizontalLineToRelative(4f)
                curveToRelative(0.51f, 0f, 0.98f, -0.15f, 1.38f, -0.41f)
                lineToRelative(-3.03f, -3.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(2.12f, 14.6f)
                close()
            }
        }.build()
        return _TabDesktopImage16!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopImage16: ImageVector? = null
