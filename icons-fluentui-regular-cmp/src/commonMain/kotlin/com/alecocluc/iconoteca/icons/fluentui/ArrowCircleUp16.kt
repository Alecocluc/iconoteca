package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCircleUp16: ImageVector
    get() {
        if (_ArrowCircleUp16 != null) {
            return _ArrowCircleUp16!!
        }
        _ArrowCircleUp16 = ImageVector.Builder(
            name = "ArrowCircleUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(5.15f, 7.15f)
                lineToRelative(2.5f, -2.5f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(8.5f, 6.21f)
                verticalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(6.2f)
                lineTo(5.85f, 7.86f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                close()
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcTo(7f, 7f, 0f, false, false, 8f, 1f)
                close()
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcTo(6f, 6f, 0f, false, true, 2f, 8f)
                close()
            }
        }.build()
        return _ArrowCircleUp16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleUp16: ImageVector? = null
