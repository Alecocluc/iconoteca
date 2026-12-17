package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowFlowDiagonalUpRight48: ImageVector
    get() {
        if (_ArrowFlowDiagonalUpRight48 != null) {
            return _ArrowFlowDiagonalUpRight48!!
        }
        _ArrowFlowDiagonalUpRight48 = ImageVector.Builder(
            name = "ArrowFlowDiagonalUpRight48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(38.75f, 24f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(12.27f)
                lineTo(20.47f, 29.3f)
                arcToRelative(8f, 8f, 0f, true, true, -1.77f, -1.77f)
                lineTo(35.73f, 10.5f)
                horizontalLineTo(25.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                close()
                moveTo(14f, 39.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, 11f)
                close()
            }
        }.build()
        return _ArrowFlowDiagonalUpRight48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFlowDiagonalUpRight48: ImageVector? = null
