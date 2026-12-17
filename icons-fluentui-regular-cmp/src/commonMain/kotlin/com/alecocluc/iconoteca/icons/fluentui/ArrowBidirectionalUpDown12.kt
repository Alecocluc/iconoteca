package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowBidirectionalUpDown12: ImageVector
    get() {
        if (_ArrowBidirectionalUpDown12 != null) {
            return _ArrowBidirectionalUpDown12!!
        }
        _ArrowBidirectionalUpDown12 = ImageVector.Builder(
            name = "ArrowBidirectionalUpDown12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.35f, 4.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(2.5f, -2.5f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineTo(6f, 2.71f)
                verticalLineToRelative(6.58f)
                lineToRelative(1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(5f, 9.29f)
                verticalLineTo(2.71f)
                lineTo(3.35f, 4.35f)
                close()
            }
        }.build()
        return _ArrowBidirectionalUpDown12!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBidirectionalUpDown12: ImageVector? = null
