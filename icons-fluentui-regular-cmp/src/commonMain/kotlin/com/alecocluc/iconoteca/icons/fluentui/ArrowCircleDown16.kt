package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCircleDown16: ImageVector
    get() {
        if (_ArrowCircleDown16 != null) {
            return _ArrowCircleDown16!!
        }
        _ArrowCircleDown16 = ImageVector.Builder(
            name = "ArrowCircleDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(5.15f, 8.85f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(8.5f, 9.79f)
                verticalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4.8f)
                lineTo(5.85f, 8.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                close()
                moveTo(8f, 15f)
                arcTo(7f, 7f, 0f, true, true, 8f, 1f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, 14f)
                close()
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, true, false, 12f, 0f)
                arcTo(6f, 6f, 0f, false, false, 2f, 8f)
                close()
            }
        }.build()
        return _ArrowCircleDown16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleDown16: ImageVector? = null
