package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCircleDownRight20: ImageVector
    get() {
        if (_ArrowCircleDownRight20 != null) {
            return _ArrowCircleDownRight20!!
        }
        _ArrowCircleDownRight20 = ImageVector.Builder(
            name = "ArrowCircleDownRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.85f, 12.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.14f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(3.8f)
                lineTo(7.14f, 7.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(12f, 11.29f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.14f, 0.35f)
                close()
                moveTo(10f, 18f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(7f, -8f)
                arcToRelative(7f, 7f, 0f, true, true, -14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
            }
        }.build()
        return _ArrowCircleDownRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleDownRight20: ImageVector? = null
