package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowMinimize28: ImageVector
    get() {
        if (_ArrowMinimize28 != null) {
            return _ArrowMinimize28!!
        }
        _ArrowMinimize28 = ImageVector.Builder(
            name = "ArrowMinimize28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 15f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.88f)
                verticalLineTo(24f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0.12f)
                verticalLineTo(18.4f)
                lineToRelative(-7.3f, 7.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.49f, -1.32f)
                lineToRelative(0.08f, -0.1f)
                lineTo(9.6f, 17f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.88f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, 0.88f, -1f)
                horizontalLineTo(12f)
                horizontalLineTo(4f)
                close()
                moveTo(25.7f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.09f, 1.31f)
                lineToRelative(-0.08f, 0.1f)
                lineTo(18.4f, 11f)
                horizontalLineTo(24f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.88f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, -0.88f, 1f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.88f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, -0.12f)
                verticalLineTo(9.6f)
                lineToRelative(7.3f, -7.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                close()
            }
        }.build()
        return _ArrowMinimize28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMinimize28: ImageVector? = null
