package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DesktopCursor16: ImageVector
    get() {
        if (_DesktopCursor16 != null) {
            return _DesktopCursor16!!
        }
        _DesktopCursor16 = ImageVector.Builder(
            name = "DesktopCursor16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 2f)
                curveTo(2.67f, 2f, 2f, 2.67f, 2f, 3.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(8f)
                verticalLineToRelative(-1f)
                horizontalLineTo(7f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1f)
                verticalLineTo(8.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.58f, -1.04f)
                lineToRelative(3.35f, 3.48f)
                curveToRelative(0.05f, -0.14f, 0.07f, -0.29f, 0.07f, -0.44f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(6.36f, 6.15f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9f, 8.5f)
                verticalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.9f, 0.3f)
                lineToRelative(1.38f, -1.91f)
                lineToRelative(2.4f, 0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.47f, -0.83f)
                lineTo(9.86f, 8.15f)
                close()
            }
        }.build()
        return _DesktopCursor16!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopCursor16: ImageVector? = null
