package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowTurnBidirectionalDownRight24: ImageVector
    get() {
        if (_ArrowTurnBidirectionalDownRight24 != null) {
            return _ArrowTurnBidirectionalDownRight24!!
        }
        _ArrowTurnBidirectionalDownRight24 = ImageVector.Builder(
            name = "ArrowTurnBidirectionalDownRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.7f, 3.3f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, 1.4f)
                lineTo(18.58f, 7f)
                horizontalLineTo(11.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7f, 11.5f)
                verticalLineToRelative(7.09f)
                lineToRelative(-2.3f, -2.3f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, 1.42f)
                lineToRelative(4f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.42f)
                lineTo(9f, 18.6f)
                verticalLineTo(11.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 11.5f, 9f)
                horizontalLineToRelative(7.09f)
                lineToRelative(-2.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, 1.4f)
                lineToRelative(4f, -4f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                lineToRelative(-4f, -4f)
                close()
            }
        }.build()
        return _ArrowTurnBidirectionalDownRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnBidirectionalDownRight24: ImageVector? = null
