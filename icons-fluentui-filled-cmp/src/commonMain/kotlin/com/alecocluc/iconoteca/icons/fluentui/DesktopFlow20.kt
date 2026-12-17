package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DesktopFlow20: ImageVector
    get() {
        if (_DesktopFlow20 != null) {
            return _DesktopFlow20!!
        }
        _DesktopFlow20 = ImageVector.Builder(
            name = "DesktopFlow20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2.5f)
                curveToRelative(0f, -0.18f, 0.03f, -0.34f, 0.09f, -0.5f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 2f, 2f, 2.67f, 2f, 3.5f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(2f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(13f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.1f, -0.47f)
                lineToRelative(-0.25f, 0.76f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12f, 9f)
                verticalLineToRelative(0.51f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-3f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 9.5f)
                verticalLineToRelative(-3f)
                curveTo(6f, 5.67f, 6.67f, 5f, 7.5f, 5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.43f, 0f, 0.82f, 0.18f, 1.1f, 0.47f)
                lineToRelative(0.25f, -0.76f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 3f)
                verticalLineTo(2.5f)
                close()
                moveTo(12f, 15f)
                verticalLineToRelative(2f)
                horizontalLineTo(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(3.5f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(4f)
                horizontalLineToRelative(-0.78f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.42f, 1.03f)
                lineToRelative(-0.55f, 1.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.47f, 0.34f)
                horizontalLineTo(11f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(0.78f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.42f, -1.03f)
                lineToRelative(0.55f, -1.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.47f, -0.34f)
                horizontalLineTo(15f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _DesktopFlow20!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopFlow20: ImageVector? = null
