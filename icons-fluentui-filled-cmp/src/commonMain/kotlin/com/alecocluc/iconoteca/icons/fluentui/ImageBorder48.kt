package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageBorder48: ImageVector
    get() {
        if (_ImageBorder48 != null) {
            return _ImageBorder48!!
        }
        _ImageBorder48 = ImageVector.Builder(
            name = "ImageBorder48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.35f, 25.1f)
                lineToRelative(-6.85f, 6.85f)
                verticalLineTo(14.5f)
                horizontalLineToRelative(19f)
                verticalLineToRelative(17.45f)
                lineToRelative(-6.85f, -6.85f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -5.3f, 0f)
                close()
                moveTo(29f, 16.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveToRelative(-4.12f, 10.37f)
                lineToRelative(6.64f, 6.63f)
                horizontalLineTo(16.48f)
                lineToRelative(6.64f, -6.63f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                close()
                moveTo(6f, 12.25f)
                curveTo(6f, 8.8f, 8.8f, 6f, 12.25f, 6f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(42f, 39.2f, 39.2f, 42f, 35.75f, 42f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-23.5f)
                close()
                moveToRelative(7.25f, -0.25f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(21.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(21.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-21.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-21.5f)
                close()
            }
        }.build()
        return _ImageBorder48!!
    }

@Suppress("ObjectPropertyName")
private var _ImageBorder48: ImageVector? = null
