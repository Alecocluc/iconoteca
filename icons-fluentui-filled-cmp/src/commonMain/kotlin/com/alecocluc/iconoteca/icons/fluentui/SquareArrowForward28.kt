package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SquareArrowForward28: ImageVector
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
                arcTo(7.5f, 7.5f, 0f, false, false, 14.5f, 25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(6.75f)
                close()
                moveTo(20.5f, 27f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 0f, -13f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 0f, 13f)
                close()
                moveToRelative(1.65f, -9.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineTo(23.29f, 19f)
                horizontalLineToRelative(-2.54f)
                arcTo(3.75f, 3.75f, 0f, false, false, 17f, 22.75f)
                verticalLineTo(23f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20.75f, 20f)
                horizontalLineToRelative(2.54f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                close()
            }
        }.build()
        return _SquareArrowForward28!!
    }

@Suppress("ObjectPropertyName")
private var _SquareArrowForward28: ImageVector? = null
