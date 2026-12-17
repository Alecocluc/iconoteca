package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoMultiple20: ImageVector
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
                horizontalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, false, true, 2.95f, 2.44f)
                lineToRelative(1.7f, -1.17f)
                curveToRelative(1f, -0.69f, 2.35f, 0.03f, 2.35f, 1.23f)
                verticalLineToRelative(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.35f, 1.23f)
                lineToRelative(-1.7f, -1.17f)
                arcTo(3f, 3f, 0f, false, true, 11f, 14f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(7f)
                close()
                moveToRelative(10f, 3.39f)
                lineToRelative(2.21f, 1.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.79f, -0.41f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.79f, -0.4f)
                lineTo(14f, 7.6f)
                verticalLineToRelative(2.78f)
                close()
                moveTo(7f, 5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(7f)
                close()
                moveTo(3f, 7f)
                verticalLineToRelative(-0.24f)
                arcTo(3f, 3f, 0f, false, false, 2f, 9f)
                verticalLineToRelative(2f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, 5f)
                horizontalLineToRelative(2f)
                arcToRelative(3f, 3f, 0f, false, false, 2.24f, -1f)
                horizontalLineTo(7f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(7f)
                close()
            }
        }.build()
        return _VideoMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoMultiple20: ImageVector? = null
