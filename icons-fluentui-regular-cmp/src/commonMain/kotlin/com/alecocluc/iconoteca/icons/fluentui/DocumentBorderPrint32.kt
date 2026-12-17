package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentBorderPrint32: ImageVector
    get() {
        if (_DocumentBorderPrint32 != null) {
            return _DocumentBorderPrint32!!
        }
        _DocumentBorderPrint32 = ImageVector.Builder(
            name = "DocumentBorderPrint32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 2f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(6.02f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -1.43f, -2f)
                horizontalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(9.5f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.54f, 0f, 1.05f, 0.12f, 1.5f, 0.34f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(9f)
                close()
                moveToRelative(14f, 5.25f)
                verticalLineToRelative(8.25f)
                horizontalLineToRelative(-2f)
                verticalLineTo(8f)
                horizontalLineTo(11f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-3.25f)
                curveTo(9.56f, 26f, 9f, 25.44f, 9f, 24.75f)
                verticalLineTo(7.25f)
                curveTo(9f, 6.56f, 9.56f, 6f, 10.25f, 6f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                close()
                moveTo(19.5f, 17f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-0.25f)
                curveTo(16.01f, 20f, 15f, 21f, 15f, 22.25f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(0.75f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                horizontalLineToRelative(0.75f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-0.25f)
                verticalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(-0.5f, 3f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(0f, 6.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(29f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _DocumentBorderPrint32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentBorderPrint32: ImageVector? = null
