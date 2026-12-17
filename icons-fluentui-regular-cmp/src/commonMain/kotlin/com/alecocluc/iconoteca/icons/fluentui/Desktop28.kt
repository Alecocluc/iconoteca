package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Desktop28: ImageVector
    get() {
        if (_Desktop28 != null) {
            return _Desktop28!!
        }
        _Desktop28 = ImageVector.Builder(
            name = "Desktop28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.75f, 25f)
                horizontalLineTo(8.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(10f)
                verticalLineTo(21f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 21f, 2f, 20f, 2f, 18.75f)
                verticalLineTo(5.25f)
                curveTo(2f, 4.01f, 3f, 3f, 4.25f, 3f)
                horizontalLineToRelative(19.5f)
                curveTo(24.99f, 3f, 26f, 4f, 26f, 5.25f)
                verticalLineToRelative(13.5f)
                curveTo(26f, 20f, 25f, 21f, 23.75f, 21f)
                horizontalLineTo(18f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(1.75f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                curveToRelative(0f, 0.38f, -0.28f, 0.7f, -0.65f, 0.74f)
                lineToRelative(-0.1f, 0.01f)
                horizontalLineTo(8.25f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(-3.25f, -4f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(5f)
                verticalLineTo(21f)
                close()
                moveToRelative(7.25f, -16.5f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.42f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(19.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.33f, 0.75f, -0.75f)
                verticalLineTo(5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _Desktop28!!
    }

@Suppress("ObjectPropertyName")
private var _Desktop28: ImageVector? = null
