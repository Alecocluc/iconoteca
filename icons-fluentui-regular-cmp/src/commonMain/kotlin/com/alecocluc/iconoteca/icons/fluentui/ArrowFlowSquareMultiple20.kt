package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowFlowSquareMultiple20: ImageVector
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
                horizontalLineToRelative(1.1f)
                curveToRelative(0.34f, 0.6f, 0.99f, 1f, 1.73f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, -1.73f)
                verticalLineToRelative(-1.1f)
                close()
                moveTo(12f, 2f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(7f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(8.43f)
                arcToRelative(2f, 2f, 0f, false, false, 1f, 0f)
                verticalLineTo(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -1.95f, 1.58f)
                arcToRelative(2f, 2f, 0f, false, false, -1.02f, -0.02f)
                arcTo(3f, 3f, 0f, false, true, 5f, 2f)
                horizontalLineToRelative(7f)
                close()
                moveTo(2.5f, 5.5f)
                curveToRelative(0.37f, 0f, 0.7f, 0.2f, 0.87f, 0.5f)
                horizontalLineToRelative(0.83f)
                curveToRelative(1.3f, 0f, 2.5f, 0.65f, 3.22f, 1.72f)
                curveTo(7.95f, 8.52f, 8.84f, 9f, 9.8f, 9f)
                horizontalLineToRelative(1.5f)
                lineTo(9.64f, 7.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.7f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineTo(11.29f, 10f)
                horizontalLineTo(9.8f)
                curveToRelative(-1.3f, 0f, -2.5f, -0.65f, -3.22f, -1.72f)
                arcTo(2.87f, 2.87f, 0f, false, false, 4.2f, 7f)
                horizontalLineToRelative(-0.83f)
                arcToRelative(1f, 1f, 0f, true, true, -0.87f, -1.5f)
                close()
            }
        }.build()
        return _ArrowFlowSquareMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFlowSquareMultiple20: ImageVector? = null
