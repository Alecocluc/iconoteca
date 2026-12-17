package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowFlowSquareMultiple20: ImageVector
    get() {
        if (_ArrowFlowSquareMultiple20 != null) {
            return _ArrowFlowSquareMultiple20!!
        }
        _ArrowFlowSquareMultiple20 = ImageVector.Builder(
            name = "ArrowFlowSquareMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 5.17f)
                arcTo(3f, 3f, 0f, false, true, 18f, 8f)
                verticalLineToRelative(5f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, 5f)
                horizontalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, true, -2.83f, -2f)
                horizontalLineTo(12f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(5.17f)
                close()
                moveTo(12f, 2f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(7f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(8.18f)
                arcTo(1.75f, 1.75f, 0f, false, false, 4.18f, 7f)
                horizontalLineToRelative(0.52f)
                curveToRelative(0.96f, 0f, 1.85f, 0.48f, 2.38f, 1.28f)
                arcTo(3.87f, 3.87f, 0f, false, false, 10.3f, 10f)
                horizontalLineToRelative(1f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(11.29f, 9f)
                horizontalLineToRelative(-0.99f)
                curveToRelative(-0.96f, 0f, -1.85f, -0.48f, -2.38f, -1.28f)
                arcTo(3.87f, 3.87f, 0f, false, false, 4.7f, 6f)
                horizontalLineToRelative(-0.52f)
                arcTo(1.75f, 1.75f, 0f, false, false, 2f, 4.82f)
                arcTo(3f, 3f, 0f, false, true, 5f, 2f)
                horizontalLineToRelative(7f)
                close()
                moveTo(2.5f, 5.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _ArrowFlowSquareMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFlowSquareMultiple20: ImageVector? = null
