package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCircleDownRight12: ImageVector
    get() {
        if (_ArrowCircleDownRight12 != null) {
            return _ArrowCircleDownRight12!!
        }
        _ArrowCircleDownRight12 = ImageVector.Builder(
            name = "ArrowCircleDownRight12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 1f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcTo(5f, 5f, 0f, false, true, 6f, 1f)
                close()
                moveToRelative(1.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1.8f)
                lineTo(4.85f, 4.14f)
                lineToRelative(-0.07f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(0.07f, 0.07f)
                lineTo(6.29f, 7f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _ArrowCircleDownRight12!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleDownRight12: ImageVector? = null
