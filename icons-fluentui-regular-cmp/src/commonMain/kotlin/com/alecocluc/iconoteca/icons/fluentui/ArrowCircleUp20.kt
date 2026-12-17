package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCircleUp20: ImageVector
    get() {
        if (_ArrowCircleUp20 != null) {
            return _ArrowCircleUp20!!
        }
        _ArrowCircleUp20 = ImageVector.Builder(
            name = "ArrowCircleUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6.65f, 9.15f)
                lineToRelative(3f, -3f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(10.5f, 7.71f)
                verticalLineToRelative(5.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(7.7f)
                lineTo(7.35f, 9.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                close()
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-7f, 8f)
                arcToRelative(7f, 7f, 0f, true, true, 14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, -14f, 0f)
                close()
            }
        }.build()
        return _ArrowCircleUp20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleUp20: ImageVector? = null
