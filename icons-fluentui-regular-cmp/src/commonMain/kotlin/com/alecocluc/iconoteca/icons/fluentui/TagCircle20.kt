package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TagCircle20: ImageVector
    get() {
        if (_TagCircle20 != null) {
            return _TagCircle20!!
        }
        _TagCircle20 = ImageVector.Builder(
            name = "TagCircle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 7f)
                curveTo(6.67f, 7f, 6f, 7.67f, 6f, 8.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(4.06f)
                curveToRelative(0.4f, 0f, 0.79f, -0.14f, 1.1f, -0.39f)
                lineToRelative(1.78f, -1.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.34f)
                lineTo(12.66f, 7.4f)
                curveToRelative(-0.31f, -0.25f, -0.7f, -0.39f, -1.1f, -0.39f)
                horizontalLineTo(7.5f)
                close()
                moveTo(7f, 8.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4.06f)
                curveToRelative(0.17f, 0f, 0.34f, 0.06f, 0.47f, 0.17f)
                lineTo(13.8f, 9.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.78f)
                lineToRelative(-1.78f, 1.44f)
                curveToRelative(-0.13f, 0.11f, -0.3f, 0.17f, -0.47f, 0.17f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                close()
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-7f, 8f)
                arcToRelative(7f, 7f, 0f, true, true, 14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, -14f, 0f)
                close()
            }
        }.build()
        return _TagCircle20!!
    }

@Suppress("ObjectPropertyName")
private var _TagCircle20: ImageVector? = null
