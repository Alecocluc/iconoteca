package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowMinimize24: ImageVector
    get() {
        if (_ArrowMinimize24 != null) {
            return _ArrowMinimize24!!
        }
        _ArrowMinimize24 = ImageVector.Builder(
            name = "ArrowMinimize24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 12.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.89f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0.12f)
                verticalLineTo(15.9f)
                lineToRelative(-5.8f, 5.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.31f, 0.08f)
                lineToRelative(-0.1f, -0.08f)
                arcToRelative(1f, 1f, 0f, false, true, -0.08f, -1.32f)
                lineToRelative(0.08f, -0.1f)
                lineToRelative(5.79f, -5.78f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineToRelative(7.62f)
                close()
                moveToRelative(3f, -10.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.88f)
                verticalLineTo(8.1f)
                lineToRelative(5.8f, -5.8f)
                arcToRelative(1f, 1f, 0f, false, true, 1.31f, -0.08f)
                lineToRelative(0.1f, 0.08f)
                arcToRelative(1f, 1f, 0f, false, true, 0.08f, 1.32f)
                lineToRelative(-0.08f, 0.1f)
                lineToRelative(-5.8f, 5.8f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 1.99f)
                horizontalLineTo(13.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.88f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _ArrowMinimize24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMinimize24: ImageVector? = null
