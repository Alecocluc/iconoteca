package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Building48: ImageVector
    get() {
        if (_Building48 != null) {
            return _Building48!!
        }
        _Building48 = ImageVector.Builder(
            name = "Building48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 8.25f)
                curveTo(8f, 5.9f, 9.9f, 4f, 12.25f, 4f)
                horizontalLineToRelative(15.5f)
                curveTo(30.1f, 4f, 32f, 5.9f, 32f, 8.25f)
                verticalLineTo(19f)
                horizontalLineToRelative(3.75f)
                curveTo(38.1f, 19f, 40f, 20.9f, 40f, 23.25f)
                verticalLineToRelative(19.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(34f)
                verticalLineToRelative(-6.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-15.5f)
                curveTo(15.01f, 35f, 14f, 36f, 14f, 37.25f)
                verticalLineTo(44f)
                horizontalLineTo(9.25f)
                curveTo(8.56f, 44f, 8f, 43.44f, 8f, 42.75f)
                verticalLineTo(8.25f)
                close()
                moveTo(16.5f, 44f)
                horizontalLineToRelative(6.25f)
                verticalLineToRelative(-6.5f)
                horizontalLineTo(16.5f)
                verticalLineTo(44f)
                close()
                moveToRelative(8.75f, 0f)
                horizontalLineToRelative(6.25f)
                verticalLineToRelative(-6.5f)
                horizontalLineToRelative(-6.25f)
                verticalLineTo(44f)
                close()
                moveTo(18f, 14f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                close()
                moveToRelative(-2f, 9f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(2f, 5f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                close()
                moveToRelative(6f, -12f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(2f, 5f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                close()
                moveToRelative(-2f, 9f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(10f, -2f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                close()
            }
        }.build()
        return _Building48!!
    }

@Suppress("ObjectPropertyName")
private var _Building48: ImageVector? = null
