package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SquareArrowForward48: ImageVector
    get() {
        if (_SquareArrowForward48 != null) {
            return _SquareArrowForward48!!
        }
        _SquareArrowForward48 = ImageVector.Builder(
            name = "SquareArrowForward48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.25f, 6f)
                arcTo(5.25f, 5.25f, 0f, false, false, 6f, 11.25f)
                verticalLineToRelative(25.5f)
                curveTo(6f, 39.65f, 8.35f, 42f, 11.25f, 42f)
                horizontalLineToRelative(12.8f)
                arcTo(13f, 13f, 0f, false, true, 42f, 24.04f)
                verticalLineTo(11.25f)
                curveTo(41.99f, 8.35f, 39.64f, 6f, 36.74f, 6f)
                horizontalLineToRelative(-25.5f)
                close()
                moveTo(24f, 35f)
                arcToRelative(11f, 11f, 0f, true, false, 22f, 0f)
                arcToRelative(11f, 11f, 0f, false, false, -22f, 0f)
                close()
                moveToRelative(14.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, -1.4f)
                lineToRelative(3f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.4f)
                lineToRelative(1.29f, -1.3f)
                horizontalLineTo(34f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(5.59f)
                lineToRelative(-1.3f, -1.3f)
                close()
            }
        }.build()
        return _SquareArrowForward48!!
    }

@Suppress("ObjectPropertyName")
private var _SquareArrowForward48: ImageVector? = null
