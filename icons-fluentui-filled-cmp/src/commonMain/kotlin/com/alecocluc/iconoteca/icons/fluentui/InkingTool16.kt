package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.InkingTool16: ImageVector
    get() {
        if (_InkingTool16 != null) {
            return _InkingTool16!!
        }
        _InkingTool16 = ImageVector.Builder(
            name = "InkingTool16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.1f)
                verticalLineToRelative(1f)
                curveTo(1f, 4.33f, 1.67f, 5f, 2.5f, 5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(2f)
                close()
                moveToRelative(4.5f, 12f)
                curveToRelative(0.02f, 0.41f, 0.12f, 0.86f, 0.32f, 1.23f)
                curveToRelative(0.21f, 0.39f, 0.6f, 0.76f, 1.17f, 0.77f)
                horizontalLineTo(8f)
                curveToRelative(0.58f, 0f, 0.97f, -0.38f, 1.18f, -0.77f)
                curveToRelative(0.2f, -0.37f, 0.3f, -0.82f, 0.31f, -1.23f)
                horizontalLineTo(6.51f)
                close()
                moveToRelative(3.48f, -1.55f)
                lineTo(12.74f, 6f)
                horizontalLineTo(3.26f)
                lineToRelative(2.76f, 5.45f)
                arcToRelative(1f, 1f, 0f, false, false, 0.89f, 0.55f)
                horizontalLineToRelative(2.18f)
                arcToRelative(1f, 1f, 0f, false, false, 0.89f, -0.55f)
                close()
            }
        }.build()
        return _InkingTool16!!
    }

@Suppress("ObjectPropertyName")
private var _InkingTool16: ImageVector? = null
