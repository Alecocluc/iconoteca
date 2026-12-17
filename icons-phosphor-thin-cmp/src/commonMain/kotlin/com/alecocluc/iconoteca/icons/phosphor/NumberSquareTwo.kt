package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberSquareTwo: ImageVector
    get() {
        if (_NumberSquareTwo != null) {
            return _NumberSquareTwo!!
        }
        _NumberSquareTwo = ImageVector.Builder(
            name = "NumberSquareTwo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 36f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 48f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 208f, 36f)
                close()
                moveToRelative(4f, 172f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(-56f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, -3.2f, -6.4f)
                lineTo(144f, 116f)
                arcTo(20f, 20f, 0f, false, false, 140f, 88f)
                arcTo(20f, 20f, 0f, false, false, 112f, 92f)
                arcToRelative(20.23f, 20.23f, 0f, false, false, -2.89f, 5.37f)
                arcToRelative(4f, 4f, 0f, false, true, -7.55f, -2.66f)
                arcToRelative(28.34f, 28.34f, 0f, false, true, 4f, -7.52f)
                arcToRelative(28f, 28f, 0f, true, true, 44.72f, 33.7f)
                lineTo(112f, 172f)
                horizontalLineToRelative(40f)
                arcTo(4f, 4f, 0f, false, true, 156f, 176f)
                close()
            }
        }.build()
        return _NumberSquareTwo!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareTwo: ImageVector? = null
