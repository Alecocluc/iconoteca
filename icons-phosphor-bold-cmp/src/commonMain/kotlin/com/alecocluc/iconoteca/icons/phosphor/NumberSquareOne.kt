package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberSquareOne: ImageVector
    get() {
        if (_NumberSquareOne != null) {
            return _NumberSquareOne!!
        }
        _NumberSquareOne = ImageVector.Builder(
            name = "NumberSquareOne",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 28f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveToRelative(-4f, 176f)
                horizontalLineTo(52f)
                verticalLineTo(52f)
                horizontalLineTo(204f)
                close()
                moveTo(98f, 102.66f)
                arcTo(12f, 12f, 0f, false, true, 101.34f, 86f)
                lineToRelative(24f, -16f)
                arcTo(12f, 12f, 0f, false, true, 144f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(102.42f)
                lineTo(114.66f, 106f)
                arcTo(12f, 12f, 0f, false, true, 98f, 102.66f)
                close()
            }
        }.build()
        return _NumberSquareOne!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareOne: ImageVector? = null
