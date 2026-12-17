package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowBidirectionalUpDown16: ImageVector
    get() {
        if (_ArrowBidirectionalUpDown16 != null) {
            return _ArrowBidirectionalUpDown16!!
        }
        _ArrowBidirectionalUpDown16 = ImageVector.Builder(
            name = "ArrowBidirectionalUpDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.85f, 5.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(3f, -3f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(8f, 3.71f)
                verticalLineToRelative(8.58f)
                lineToRelative(2.15f, -2.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineTo(7f, 12.29f)
                verticalLineTo(3.71f)
                lineTo(4.85f, 5.85f)
                close()
            }
        }.build()
        return _ArrowBidirectionalUpDown16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBidirectionalUpDown16: ImageVector? = null
