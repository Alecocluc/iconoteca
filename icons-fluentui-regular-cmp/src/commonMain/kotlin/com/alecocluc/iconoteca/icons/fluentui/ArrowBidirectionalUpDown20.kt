package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowBidirectionalUpDown20: ImageVector
    get() {
        if (_ArrowBidirectionalUpDown20 != null) {
            return _ArrowBidirectionalUpDown20!!
        }
        _ArrowBidirectionalUpDown20 = ImageVector.Builder(
            name = "ArrowBidirectionalUpDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.35f, 7.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(3.5f, -3.5f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(10f, 4.71f)
                verticalLineToRelative(10.58f)
                lineToRelative(2.65f, -2.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineTo(9f, 15.29f)
                verticalLineTo(4.71f)
                lineTo(6.35f, 7.35f)
                close()
            }
        }.build()
        return _ArrowBidirectionalUpDown20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBidirectionalUpDown20: ImageVector? = null
