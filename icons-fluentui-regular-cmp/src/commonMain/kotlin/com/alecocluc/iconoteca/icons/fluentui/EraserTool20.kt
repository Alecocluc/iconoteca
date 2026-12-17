package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EraserTool20: ImageVector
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
                moveTo(3.5f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(12f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(12f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-7f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-12f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(0.5f, 9f)
                verticalLineToRelative(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 17f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(11f)
                horizontalLineTo(4f)
                close()
                moveToRelative(12f, -1f)
                verticalLineTo(7f)
                horizontalLineTo(4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(12f)
                close()
            }
        }.build()
        return _EraserTool20!!
    }

@Suppress("ObjectPropertyName")
private var _EraserTool20: ImageVector? = null
