package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSyncCircle16: ImageVector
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
                moveTo(5.5f, 8f)
                horizontalLineToRelative(1.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.1f, 1f)
                horizontalLineToRelative(-0.32f)
                arcToRelative(1.67f, 1.67f, 0f, false, false, 2.53f, 0.16f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.72f, 0.69f)
                arcTo(2.66f, 2.66f, 0f, false, true, 6f, 9.76f)
                verticalLineTo(10.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, -0.1f)
                verticalLineTo(8.41f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5.5f, 8f)
                close()
                moveTo(8f, 5.33f)
                curveToRelative(0.79f, 0f, 1.5f, 0.35f, 2f, 0.9f)
                verticalLineToRelative(-0.32f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0.1f)
                verticalLineToRelative(1.58f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.41f)
                horizontalLineTo(8.91f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.1f, -1f)
                horizontalLineToRelative(0.32f)
                arcToRelative(1.67f, 1.67f, 0f, false, false, -2.53f, -0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.73f, -0.7f)
                curveToRelative(0.5f, -0.52f, 1.2f, -0.82f, 1.93f, -0.82f)
                close()
            }
        }.build()
        return _ArrowSyncCircle16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSyncCircle16: ImageVector? = null
