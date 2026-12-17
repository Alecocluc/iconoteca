package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowMinimizeTopLeftBottomRight16: ImageVector
    get() {
        if (_ArrowMinimizeTopLeftBottomRight16 != null) {
            return _ArrowMinimizeTopLeftBottomRight16!!
        }
        _ArrowMinimizeTopLeftBottomRight16 = ImageVector.Builder(
            name = "ArrowMinimizeTopLeftBottomRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1.8f)
                lineToRelative(3.15f, 3.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(10f, 10.71f)
                verticalLineToRelative(1.79f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(9.6f)
                curveToRelative(0f, -0.33f, 0.27f, -0.6f, 0.6f, -0.6f)
                horizontalLineToRelative(2.9f)
                close()
                moveTo(2.15f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineTo(6f, 5.29f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineToRelative(2.9f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.6f, 0.6f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.8f)
                lineTo(2.14f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _ArrowMinimizeTopLeftBottomRight16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMinimizeTopLeftBottomRight16: ImageVector? = null
