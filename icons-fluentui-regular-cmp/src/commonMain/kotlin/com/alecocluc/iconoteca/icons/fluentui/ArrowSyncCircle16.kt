package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSyncCircle16: ImageVector
    get() {
        if (_ArrowSyncCircle16 != null) {
            return _ArrowSyncCircle16!!
        }
        _ArrowSyncCircle16 = ImageVector.Builder(
            name = "ArrowSyncCircle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcTo(6f, 6f, 0f, false, false, 8f, 2f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcTo(5f, 5f, 0f, false, true, 8f, 3f)
                close()
                moveTo(7f, 8f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.41f)
                verticalLineTo(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0.1f)
                verticalLineTo(9.75f)
                arcToRelative(2.67f, 2.67f, 0f, false, false, 3.92f, 0.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.72f, -0.7f)
                arcTo(1.66f, 1.66f, 0f, false, true, 6.67f, 9f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.09f, -1f)
                horizontalLineToRelative(-0.1f)
                close()
                moveToRelative(1f, -2.67f)
                curveToRelative(-0.74f, 0f, -1.43f, 0.3f, -1.93f, 0.83f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.73f, 0.69f)
                arcTo(1.66f, 1.66f, 0f, false, true, 9.33f, 7f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.09f, 1f)
                horizontalLineToRelative(1.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.41f)
                verticalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, -0.09f)
                verticalLineToRelative(0.33f)
                curveToRelative(-0.5f, -0.56f, -1.21f, -0.9f, -2f, -0.9f)
                close()
            }
        }.build()
        return _ArrowSyncCircle16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSyncCircle16: ImageVector? = null
