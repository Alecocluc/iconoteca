package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SquareArrowForward28: ImageVector
    get() {
        if (_SquareArrowForward28 != null) {
            return _SquareArrowForward28!!
        }
        _SquareArrowForward28 = ImageVector.Builder(
            name = "SquareArrowForward28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                verticalLineToRelative(7.75f)
                arcToRelative(7.49f, 7.49f, 0f, false, false, -1.5f, -0.88f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(6.75f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(14.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(6.87f)
                curveToRelative(0.24f, 0.54f, 0.53f, 1.04f, 0.88f, 1.5f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(6.75f)
                close()
                moveTo(14f, 20.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -13f, 0f)
                close()
                moveToRelative(8.15f, -2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(23.29f, 20f)
                horizontalLineToRelative(-2.54f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18f, 22.75f)
                verticalLineTo(23f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 20.75f, 19f)
                horizontalLineToRelative(2.54f)
                lineToRelative(-1.14f, -1.15f)
                close()
            }
        }.build()
        return _SquareArrowForward28!!
    }

@Suppress("ObjectPropertyName")
private var _SquareArrowForward28: ImageVector? = null
