package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowFlowSquareMultiple16: ImageVector
    get() {
        if (_ArrowFlowSquareMultiple16 != null) {
            return _ArrowFlowSquareMultiple16!!
        }
        _ArrowFlowSquareMultiple16 = ImageVector.Builder(
            name = "ArrowFlowSquareMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 4.5f)
                curveToRelative(0.6f, 0.46f, 1f, 1.18f, 1f, 2f)
                verticalLineToRelative(3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 9.5f, 14f)
                horizontalLineToRelative(-3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -1f)
                horizontalLineToRelative(5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 13f, 9.5f)
                verticalLineToRelative(-5f)
                close()
                moveTo(9.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12f, 4.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 12f)
                horizontalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 9.5f)
                verticalLineTo(7.43f)
                arcToRelative(2f, 2f, 0f, false, false, 1f, 0f)
                verticalLineTo(9.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-5f)
                curveToRelative(-0.51f, 0f, -0.97f, 0.26f, -1.24f, 0.65f)
                arcToRelative(2f, 2f, 0f, false, false, -1.06f, -0.12f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-7f, 2.5f)
                curveToRelative(0.37f, 0f, 0.7f, 0.2f, 0.87f, 0.5f)
                horizontalLineToRelative(0.38f)
                arcToRelative(3f, 3f, 0f, false, true, 2.4f, 1.2f)
                arcToRelative(2f, 2f, 0f, false, false, 1.6f, 0.8f)
                horizontalLineToRelative(0.54f)
                lineTo(7.15f, 5.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineTo(8.29f, 8f)
                horizontalLineToRelative(-0.54f)
                arcToRelative(3f, 3f, 0f, false, true, -2.4f, -1.2f)
                arcToRelative(2f, 2f, 0f, false, false, -1.6f, -0.8f)
                horizontalLineToRelative(-0.38f)
                arcToRelative(1f, 1f, 0f, true, true, -0.87f, -1.5f)
                close()
            }
        }.build()
        return _ArrowFlowSquareMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFlowSquareMultiple16: ImageVector? = null
