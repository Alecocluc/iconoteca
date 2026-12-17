package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSort16: ImageVector
    get() {
        if (_ArrowSort16 != null) {
            return _ArrowSort16!!
        }
        _ArrowSort16 = ImageVector.Builder(
            name = "ArrowSort16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineTo(4f, 3.71f)
                verticalLineToRelative(9.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(3.7f)
                lineToRelative(2.15f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineToRelative(-3f, -3f)
                close()
                moveToRelative(6.3f, 11.71f)
                curveToRelative(0.2f, 0.19f, 0.5f, 0.19f, 0.7f, 0f)
                lineToRelative(3f, -2.9f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.72f)
                lineTo(12f, 12.32f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(9.82f)
                lineToRelative(-2.15f, -2.08f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.72f)
                lineToRelative(3f, 2.9f)
                close()
            }
        }.build()
        return _ArrowSort16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSort16: ImageVector? = null
