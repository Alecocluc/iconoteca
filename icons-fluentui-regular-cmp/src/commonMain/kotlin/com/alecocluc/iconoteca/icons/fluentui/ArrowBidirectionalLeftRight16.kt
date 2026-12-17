package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowBidirectionalLeftRight16: ImageVector
    get() {
        if (_ArrowBidirectionalLeftRight16 != null) {
            return _ArrowBidirectionalLeftRight16!!
        }
        _ArrowBidirectionalLeftRight16 = ImageVector.Builder(
            name = "ArrowBidirectionalLeftRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.15f, 8.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(3.71f, 8f)
                horizontalLineToRelative(8.58f)
                lineToRelative(-2.14f, -2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(3f, 3f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(12.29f, 9f)
                horizontalLineTo(3.71f)
                lineToRelative(2.14f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineToRelative(-3f, -3f)
                close()
            }
        }.build()
        return _ArrowBidirectionalLeftRight16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBidirectionalLeftRight16: ImageVector? = null
