package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoMultiple20: ImageVector
    get() {
        if (_VideoMultiple20 != null) {
            return _VideoMultiple20!!
        }
        _VideoMultiple20 = ImageVector.Builder(
            name = "VideoMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(7f)
                close()
                moveToRelative(11.65f, 5.73f)
                lineTo(14f, 11.6f)
                verticalLineTo(6.4f)
                lineToRelative(1.65f, -1.13f)
                curveToRelative(1f, -0.69f, 2.35f, 0.03f, 2.35f, 1.23f)
                verticalLineToRelative(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.35f, 1.23f)
                close()
                moveTo(3f, 6.76f)
                lineTo(3f, 7f)
                verticalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(3.24f)
                arcTo(3f, 3f, 0f, false, true, 8f, 16f)
                horizontalLineTo(7f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, -5f)
                verticalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, true, 1f, -2.24f)
                close()
            }
        }.build()
        return _VideoMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoMultiple20: ImageVector? = null
