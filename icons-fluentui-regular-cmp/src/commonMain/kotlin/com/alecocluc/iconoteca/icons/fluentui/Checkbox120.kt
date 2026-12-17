package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Checkbox120: ImageVector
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
                curveToRelative(-0.22f, 0.08f, -0.44f, 0.1f, -0.67f, 0.08f)
                arcTo(2f, 2f, 0f, false, true, 14f, 16f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5.75f)
                lineToRelative(0.6f, -0.45f)
                curveToRelative(0.12f, -0.1f, 0.26f, -0.16f, 0.4f, -0.21f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(7.85f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(8.5f, 11.79f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(5f, -5f)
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
