package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CheckmarkCircleSquare16: ImageVector
    get() {
        if (_CheckmarkCircleSquare16 != null) {
            return _CheckmarkCircleSquare16!!
        }
        _CheckmarkCircleSquare16 = ImageVector.Builder(
            name = "CheckmarkCircleSquare16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 5.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 7f, 0f)
                close()
                moveToRelative(1f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, 7f)
                verticalLineToRelative(-1.52f)
                curveToRelative(0.34f, -0.03f, 0.68f, -0.1f, 1f, -0.19f)
                verticalLineToRelative(1.71f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-1.7f)
                curveToRelative(0.09f, -0.32f, 0.15f, -0.66f, 0.18f, -1f)
                horizontalLineToRelative(1.52f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 8.5f)
                verticalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6f, 12.5f)
                close()
                moveToRelative(1.35f, -8.35f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(0.65f, 0.64f)
                lineToRelative(1.65f, -1.64f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveToRelative(5f, 5.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(10f, 10.79f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(2f, -2f)
                close()
            }
        }.build()
        return _CheckmarkCircleSquare16!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkCircleSquare16: ImageVector? = null
