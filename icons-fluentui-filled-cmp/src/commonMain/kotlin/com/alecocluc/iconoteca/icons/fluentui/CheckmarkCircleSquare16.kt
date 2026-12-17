package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CheckmarkCircleSquare16: ImageVector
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
                moveTo(5.5f, 10f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(1.85f, -5.15f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(0.65f, 0.64f)
                lineToRelative(1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                close()
                moveTo(6f, 10.98f)
                verticalLineToRelative(1.52f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8.5f, 15f)
                horizontalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 6f)
                horizontalLineToRelative(-1.52f)
                curveToRelative(-0.03f, 0.34f, -0.1f, 0.68f, -0.19f, 1f)
                horizontalLineToRelative(1.71f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-4f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7f, 12.5f)
                verticalLineToRelative(-1.7f)
                curveToRelative(-0.32f, 0.08f, -0.66f, 0.15f, -1f, 0.18f)
                close()
                moveToRelative(6.35f, -1.13f)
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
