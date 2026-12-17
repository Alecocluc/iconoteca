package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathData
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SquareTextArrowRepeatAll16: ImageVector
    get() {
        if (_SquareTextArrowRepeatAll16 != null) {
            return _SquareTextArrowRepeatAll16!!
        }
        _SquareTextArrowRepeatAll16 = ImageVector.Builder(
            name = "SquareTextArrowRepeatAll16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            group(
                clipPathData = PathData {
                    moveTo(0f, 0f)
                    horizontalLineToRelative(16f)
                    verticalLineToRelative(16f)
                    horizontalLineTo(0f)
                    close()
                },
            ) {
                path(
                    fill = SolidColor(Color(0xFF000000)),
                ) {
                    moveTo(2f, 4.5f)
                    arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                    horizontalLineToRelative(7f)
                    arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                    verticalLineToRelative(2.88f)
                    lineToRelative(-0.94f, -0.94f)
                    arcToRelative(1.6f, 1.6f, 0f, false, false, -0.06f, -0.06f)
                    verticalLineTo(4.5f)
                    curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                    horizontalLineToRelative(-7f)
                    curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                    verticalLineToRelative(7f)
                    curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                    horizontalLineToRelative(1.8f)
                    arcToRelative(4f, 4f, 0f, false, false, 0.58f, 1f)
                    horizontalLineTo(4.5f)
                    arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                    verticalLineToRelative(-7f)
                    close()
                    moveToRelative(5.35f, 4f)
                    horizontalLineTo(5.5f)
                    arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                    horizontalLineTo(10f)
                    curveToRelative(-1.01f, 0f, -1.94f, 0.38f, -2.65f, 1f)
                    close()
                    moveTo(10.5f, 6f)
                    arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                    horizontalLineToRelative(-5f)
                    arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                    horizontalLineToRelative(5f)
                    close()
                    moveToRelative(1.85f, 1.15f)
                    arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                    lineToRelative(0.64f, 0.65f)
                    horizontalLineTo(10f)
                    arcToRelative(3f, 3f, 0f, false, false, -2.4f, 4.8f)
                    arcToRelative(0.5f, 0.5f, 0f, true, false, 0.8f, -0.6f)
                    arcTo(2f, 2f, 0f, false, true, 10f, 9.5f)
                    horizontalLineToRelative(2.3f)
                    lineToRelative(-0.65f, 0.65f)
                    arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                    lineToRelative(1.5f, -1.5f)
                    arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                    lineToRelative(-1.5f, -1.5f)
                    close()
                    moveTo(15.4f, 9.7f)
                    arcToRelative(0.5f, 0.5f, 0f, false, false, -0.8f, 0.6f)
                    arcToRelative(2f, 2f, 0f, false, true, -1.6f, 3.2f)
                    horizontalLineToRelative(-2.3f)
                    lineToRelative(0.65f, -0.65f)
                    arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                    lineToRelative(-1.5f, 1.5f)
                    arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                    lineToRelative(1.5f, 1.5f)
                    arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                    lineToRelative(-0.64f, -0.65f)
                    horizontalLineTo(13f)
                    arcToRelative(3f, 3f, 0f, false, false, 2.4f, -4.8f)
                    close()
                }
            }
        }.build()
        return _SquareTextArrowRepeatAll16!!
    }

@Suppress("ObjectPropertyName")
private var _SquareTextArrowRepeatAll16: ImageVector? = null
