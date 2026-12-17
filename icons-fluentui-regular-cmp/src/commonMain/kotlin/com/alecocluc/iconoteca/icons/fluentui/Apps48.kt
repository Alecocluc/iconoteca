package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Apps48: ImageVector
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
                moveToRelative(32.01f, 7.01f)
                lineToRelative(-6.5f, 6.5f)
                curveToRelative(-0.68f, 0.69f, -0.68f, 1.8f, 0f, 2.48f)
                lineToRelative(6.5f, 6.5f)
                curveToRelative(0.34f, 0.33f, 0.77f, 0.5f, 1.21f, 0.51f)
                horizontalLineToRelative(0.06f)
                curveToRelative(0.44f, 0f, 0.87f, -0.18f, 1.2f, -0.51f)
                lineToRelative(6.5f, -6.5f)
                curveToRelative(0.7f, -0.69f, 0.7f, -1.8f, 0f, -2.48f)
                lineToRelative(-6.5f, -6.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.47f, 0f)
                close()
                moveTo(29f, 23f)
                lineTo(25f, 19.01f)
                verticalLineTo(23f)
                horizontalLineToRelative(3.99f)
                close()
                moveTo(25f, 10.49f)
                lineToRelative(5.24f, -5.24f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 6.02f, 0f)
                lineToRelative(6.5f, 6.5f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 0f, 6f)
                lineTo(37.5f, 23f)
                horizontalLineToRelative(0.24f)
                curveTo(40.1f, 23f, 42f, 24.9f, 42f, 27.25f)
                verticalLineToRelative(10.5f)
                curveTo(42f, 40.1f, 40.1f, 42f, 37.75f, 42f)
                horizontalLineToRelative(-27.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 6f, 37.75f)
                verticalLineToRelative(-27.5f)
                curveTo(6f, 7.9f, 7.9f, 6f, 10.25f, 6f)
                horizontalLineToRelative(10.5f)
                curveTo(23.1f, 6f, 25f, 7.9f, 25f, 10.25f)
                verticalLineToRelative(0.24f)
                close()
                moveToRelative(8.2f, 15.01f)
                horizontalLineTo(25f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(12.75f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-10.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-4.54f)
                close()
                moveTo(8.5f, 10.25f)
                verticalLineTo(23f)
                horizontalLineToRelative(14f)
                verticalLineTo(10.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-10.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                close()
                moveToRelative(0f, 15.25f)
                verticalLineToRelative(12.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(22.5f)
                verticalLineToRelative(-14f)
                horizontalLineToRelative(-14f)
                close()
            }
        }.build()
        return _Apps48!!
    }

@Suppress("ObjectPropertyName")
private var _Apps48: ImageVector? = null
