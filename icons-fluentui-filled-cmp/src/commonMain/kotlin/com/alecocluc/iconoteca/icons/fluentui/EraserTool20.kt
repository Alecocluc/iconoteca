package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EraserTool20: ImageVector
    get() {
        if (_EraserTool20 != null) {
            return _EraserTool20!!
        }
        _EraserTool20 = ImageVector.Builder(
            name = "EraserTool20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(12f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.5f, 18f)
                horizontalLineToRelative(7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                verticalLineTo(2.5f)
                close()
                moveTo(4f, 10f)
                verticalLineTo(7f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(3f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _EraserTool20!!
    }

@Suppress("ObjectPropertyName")
private var _EraserTool20: ImageVector? = null
