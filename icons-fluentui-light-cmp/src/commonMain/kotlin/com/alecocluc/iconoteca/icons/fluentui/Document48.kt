package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Document48: ImageVector
    get() {
        if (_Document48 != null) {
            return _Document48!!
        }
        _Document48 = ImageVector.Builder(
            name = "Document48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 8.25f)
                curveTo(9f, 6.45f, 10.46f, 5f, 12.25f, 5f)
                horizontalLineTo(24f)
                verticalLineToRelative(10.75f)
                curveTo(24f, 18.1f, 25.9f, 20f, 28.25f, 20f)
                horizontalLineTo(39f)
                verticalLineToRelative(19.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-23.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 9f, 39.75f)
                verticalLineTo(8.25f)
                close()
                moveToRelative(31f, 11.26f)
                arcToRelative(0.64f, 0.64f, 0f, false, false, 0f, -0.04f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -1.24f, -2.92f)
                lineToRelative(-11.3f, -11.3f)
                arcTo(4.25f, 4.25f, 0f, false, false, 24.44f, 4f)
                horizontalLineToRelative(-12.2f)
                arcTo(4.25f, 4.25f, 0f, false, false, 8f, 8.25f)
                verticalLineToRelative(31.5f)
                curveTo(8f, 42.1f, 9.9f, 44f, 12.25f, 44f)
                horizontalLineToRelative(23.5f)
                curveTo(38.1f, 44f, 40f, 42.1f, 40f, 39.75f)
                verticalLineTo(19.51f)
                close()
                moveTo(25f, 5.05f)
                curveToRelative(0.66f, 0.11f, 1.27f, 0.42f, 1.74f, 0.9f)
                lineToRelative(11.3f, 11.3f)
                curveToRelative(0.49f, 0.48f, 0.8f, 1.1f, 0.91f, 1.75f)
                horizontalLineToRelative(-10.7f)
                arcTo(3.25f, 3.25f, 0f, false, true, 25f, 15.75f)
                verticalLineTo(5.05f)
                close()
            }
        }.build()
        return _Document48!!
    }

@Suppress("ObjectPropertyName")
private var _Document48: ImageVector? = null
