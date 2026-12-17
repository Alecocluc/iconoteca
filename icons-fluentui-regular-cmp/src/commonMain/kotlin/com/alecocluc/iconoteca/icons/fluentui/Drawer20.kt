package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Drawer20: ImageVector
    get() {
        if (_Drawer20 != null) {
            return _Drawer20!!
        }
        _Drawer20 = ImageVector.Builder(
            name = "Drawer20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(-4.15f, -2f)
                arcTo(1.5f, 1.5f, 0f, false, false, 3f, 13.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.78f, -0.6f, -1.42f, -1.35f, -1.5f)
                lineToRelative(-0.72f, -2f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(7.03f)
                arcToRelative(2f, 2f, 0f, false, false, -0.26f, -1f)
                lineToRelative(-1.16f, -2.02f)
                arcTo(2f, 2f, 0f, false, false, 12.84f, 3f)
                horizontalLineTo(7.16f)
                arcToRelative(2f, 2f, 0f, false, false, -1.74f, 1f)
                lineTo(4.26f, 6.05f)
                arcToRelative(2f, 2f, 0f, false, false, -0.26f, 1f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(0.07f)
                lineToRelative(-0.72f, 2f)
                close()
                moveToRelative(8.49f, -8f)
                arcToRelative(1f, 1f, 0f, false, true, 0.87f, 0.5f)
                lineToRelative(0.85f, 1.5f)
                horizontalLineTo(5.44f)
                lineToRelative(0.85f, -1.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.87f, -0.5f)
                horizontalLineToRelative(5.68f)
                close()
                moveToRelative(-0.04f, 3f)
                lineToRelative(1.78f, 5f)
                horizontalLineTo(5.42f)
                lineTo(7.2f, 7f)
                horizontalLineToRelative(5.6f)
                close()
                moveToRelative(2.7f, 6f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(11f)
                close()
                moveTo(5.43f, 9f)
                horizontalLineTo(5f)
                verticalLineTo(7f)
                horizontalLineToRelative(1.14f)
                lineToRelative(-0.71f, 2f)
                close()
                moveToRelative(9.14f, 0f)
                lineToRelative(-0.71f, -2f)
                horizontalLineTo(15f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-0.43f)
                close()
            }
        }.build()
        return _Drawer20!!
    }

@Suppress("ObjectPropertyName")
private var _Drawer20: ImageVector? = null
