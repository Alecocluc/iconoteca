package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Apps48: ImageVector
    get() {
        if (_Apps48 != null) {
            return _Apps48!!
        }
        _Apps48 = ImageVector.Builder(
            name = "Apps48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25f, 19.01f)
                lineTo(28.99f, 23f)
                horizontalLineTo(25f)
                verticalLineToRelative(-3.99f)
                close()
                moveToRelative(5.24f, -13.76f)
                lineTo(25f, 10.49f)
                verticalLineToRelative(-0.24f)
                curveTo(25f, 7.9f, 23.1f, 6f, 20.75f, 6f)
                horizontalLineToRelative(-10.5f)
                arcTo(4.25f, 4.25f, 0f, false, false, 6f, 10.25f)
                verticalLineToRelative(27.5f)
                curveTo(6f, 40.1f, 7.9f, 42f, 10.25f, 42f)
                horizontalLineToRelative(27.5f)
                curveTo(40.1f, 42f, 42f, 40.1f, 42f, 37.75f)
                verticalLineToRelative(-10.5f)
                curveTo(42f, 24.9f, 40.1f, 23f, 37.75f, 23f)
                horizontalLineToRelative(-0.24f)
                lineToRelative(5.25f, -5.24f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 0f, -6.01f)
                lineToRelative(-6.5f, -6.5f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -6.02f, 0f)
                close()
                moveTo(33.3f, 25.5f)
                horizontalLineToRelative(4.46f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(25f)
                verticalLineToRelative(-14f)
                horizontalLineTo(33.3f)
                close()
                moveToRelative(-23.04f, -17f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(23f)
                horizontalLineToRelative(-14f)
                verticalLineTo(10.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                close()
                moveToRelative(12.25f, 17f)
                verticalLineToRelative(14f)
                horizontalLineTo(10.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(25.5f)
                horizontalLineToRelative(14f)
                close()
            }
        }.build()
        return _Apps48!!
    }

@Suppress("ObjectPropertyName")
private var _Apps48: ImageVector? = null
