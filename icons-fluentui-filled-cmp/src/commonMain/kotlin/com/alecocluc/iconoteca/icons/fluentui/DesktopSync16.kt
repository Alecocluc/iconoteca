package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DesktopSync16: ImageVector
    get() {
        if (_DesktopSync16 != null) {
            return _DesktopSync16!!
        }
        _DesktopSync16 = ImageVector.Builder(
            name = "DesktopSync16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 9.74f)
                arcTo(5.5f, 5.5f, 0f, false, true, 6.26f, 2f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 2f, 2f, 2.67f, 2f, 3.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(10f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-0.76f)
                close()
                moveTo(9f, 13f)
                horizontalLineTo(7f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(1.5f, -3f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 9f)
                close()
                moveTo(12f, 3f)
                verticalLineToRelative(0.15f)
                arcToRelative(3f, 3f, 0f, false, false, -3.62f, 0.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                arcTo(2f, 2f, 0f, false, true, 11.48f, 4f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                close()
                moveToRelative(-1.55f, 5.25f)
                arcToRelative(3f, 3f, 0f, false, false, 2.17f, -0.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                arcTo(2f, 2f, 0f, false, true, 9.52f, 7f)
                horizontalLineTo(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.15f)
                arcToRelative(3f, 3f, 0f, false, false, 1.45f, 0.4f)
                close()
            }
        }.build()
        return _DesktopSync16!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopSync16: ImageVector? = null
