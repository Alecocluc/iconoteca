package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTurnBidirectionalDownRight20: ImageVector
    get() {
        if (_ArrowTurnBidirectionalDownRight20 != null) {
            return _ArrowTurnBidirectionalDownRight20!!
        }
        _ArrowTurnBidirectionalDownRight20 = ImageVector.Builder(
            name = "ArrowTurnBidirectionalDownRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(16.29f, 6f)
                horizontalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(7.3f)
                lineToRelative(-3.15f, -3.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(4f, 4f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(7f, 16.29f)
                verticalLineTo(9f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(7.3f)
                lineToRelative(-3.15f, 3.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-4f, -4f)
                close()
            }
        }.build()
        return _ArrowTurnBidirectionalDownRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnBidirectionalDownRight20: ImageVector? = null
