package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Desktop48: ImageVector
    get() {
        if (_Desktop48 != null) {
            return _Desktop48!!
        }
        _Desktop48 = ImageVector.Builder(
            name = "Desktop48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.25f, 5f)
                arcTo(4.25f, 4.25f, 0f, false, false, 4f, 9.25f)
                verticalLineToRelative(23.5f)
                curveTo(4f, 35.1f, 5.9f, 37f, 8.25f, 37f)
                horizontalLineTo(17f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(-2.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(19.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(31f)
                verticalLineTo(37f)
                horizontalLineToRelative(8.75f)
                curveTo(42.1f, 37f, 44f, 35.1f, 44f, 32.75f)
                verticalLineTo(9.25f)
                curveTo(44f, 6.9f, 42.1f, 5f, 39.75f, 5f)
                horizontalLineTo(8.25f)
                close()
                moveTo(28.5f, 37f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(-9f)
                verticalLineTo(37f)
                horizontalLineToRelative(9f)
                close()
                moveTo(6.5f, 9.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(31.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(23.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(8.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(9.25f)
                close()
            }
        }.build()
        return _Desktop48!!
    }

@Suppress("ObjectPropertyName")
private var _Desktop48: ImageVector? = null
