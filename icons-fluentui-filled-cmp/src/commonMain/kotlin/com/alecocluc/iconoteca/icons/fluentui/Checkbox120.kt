package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Checkbox120: ImageVector
    get() {
        if (_Checkbox120 != null) {
            return _Checkbox120!!
        }
        _Checkbox120 = ImageVector.Builder(
            name = "Checkbox120",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                curveToRelative(0.77f, 0f, 1.47f, -0.29f, 2f, -0.76f)
                verticalLineToRelative(-0.83f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.4f, -2.61f)
                lineToRelative(2f, -1.5f)
                curveToRelative(0.12f, -0.1f, 0.26f, -0.16f, 0.4f, -0.21f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(7.85f, 4.85f)
                lineToRelative(-5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(1.65f, 1.64f)
                lineToRelative(4.65f, -4.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                close()
                moveToRelative(3.87f, 4.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.28f, 0.45f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-4f)
                lineToRelative(-1.2f, 0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, -0.8f)
                lineToRelative(2f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.52f, -0.05f)
                close()
            }
        }.build()
        return _Checkbox120!!
    }

@Suppress("ObjectPropertyName")
private var _Checkbox120: ImageVector? = null
