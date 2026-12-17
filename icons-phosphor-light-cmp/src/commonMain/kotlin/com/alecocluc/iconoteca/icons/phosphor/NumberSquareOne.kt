package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberSquareOne: ImageVector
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
                moveTo(208f, 34f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 48f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 208f, 34f)
                close()
                moveToRelative(2f, 174f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(138f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(91.21f)
                lineTo(111.33f, 101f)
                arcToRelative(6f, 6f, 0f, false, true, -6.66f, -10f)
                lineToRelative(24f, -16f)
                arcTo(6f, 6f, 0f, false, true, 138f, 80f)
                close()
            }
        }.build()
        return _NumberSquareOne!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareOne: ImageVector? = null
