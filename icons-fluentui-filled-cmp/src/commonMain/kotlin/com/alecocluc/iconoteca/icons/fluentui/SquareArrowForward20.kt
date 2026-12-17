package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SquareArrowForward20: ImageVector
    get() {
        if (_SquareArrowForward20 != null) {
            return _SquareArrowForward20!!
        }
        _SquareArrowForward20 = ImageVector.Builder(
            name = "SquareArrowForward20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(3.6f)
                arcTo(5.5f, 5.5f, 0f, false, true, 17f, 9.6f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(8.5f, 16f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 9f)
                close()
                moveToRelative(0.9f, -6.4f)
                lineToRelative(0.9f, 0.9f)
                horizontalLineToRelative(-1.55f)
                arcTo(2.75f, 2.75f, 0f, false, false, 12f, 16.25f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(1.54f)
                lineToRelative(-0.9f, 0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, 0.7f)
                lineToRelative(1.76f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineTo(16.1f, 11.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                close()
            }
        }.build()
        return _SquareArrowForward20!!
    }

@Suppress("ObjectPropertyName")
private var _SquareArrowForward20: ImageVector? = null
