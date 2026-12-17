package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SquareTextArrowRepeatAll32: ImageVector
    get() {
        if (_SquareTextArrowRepeatAll32 != null) {
            return _SquareTextArrowRepeatAll32!!
        }
        _SquareTextArrowRepeatAll32 = ImageVector.Builder(
            name = "SquareTextArrowRepeatAll32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(10.96f)
                lineToRelative(-0.23f, -0.23f)
                curveToRelative(-0.39f, -0.4f, -0.62f, -0.88f, -0.7f, -1.39f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.72f, -1.23f)
                arcTo(6.48f, 6.48f, 0f, false, true, 14f, 23f)
                horizontalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(4.31f)
                arcTo(6.52f, 6.52f, 0f, false, true, 18f, 17f)
                horizontalLineToRelative(-8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.07f, -0.1f, 0.15f, -0.18f, 0.23f, -0.27f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.54f, 0f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.39f, 0.4f, 0.62f, 0.88f, 0.7f, 1.39f)
                curveToRelative(0.18f, -0.04f, 0.35f, -0.06f, 0.53f, -0.06f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineToRelative(-17f)
                close()
                moveTo(10f, 9f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
                moveToRelative(14.2f, 6.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.4f)
                lineToRelative(0.79f, 0.8f)
                horizontalLineTo(20.5f)
                arcToRelative(5f, 5f, 0f, false, false, -4.37f, 7.42f)
                arcToRelative(1f, 1f, 0f, false, false, 1.74f, -0.97f)
                arcTo(3f, 3f, 0f, false, true, 20.5f, 20f)
                horizontalLineToRelative(3.09f)
                lineToRelative(-0.8f, 0.8f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                lineToRelative(-2.5f, -2.5f)
                close()
                moveToRelative(5.67f, 4.78f)
                arcToRelative(1f, 1f, 0f, false, false, -1.74f, 0.97f)
                arcTo(3f, 3f, 0f, false, true, 25.5f, 26f)
                horizontalLineToRelative(-3.09f)
                lineToRelative(0.8f, -0.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.4f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.4f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.4f)
                lineToRelative(-0.8f, -0.8f)
                horizontalLineToRelative(3.09f)
                arcToRelative(5f, 5f, 0f, false, false, 4.37f, -7.42f)
                close()
            }
        }.build()
        return _SquareTextArrowRepeatAll32!!
    }

@Suppress("ObjectPropertyName")
private var _SquareTextArrowRepeatAll32: ImageVector? = null
