package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberSquareThree: ImageVector
    get() {
        if (_NumberSquareThree != null) {
            return _NumberSquareThree!!
        }
        _NumberSquareThree = ImageVector.Builder(
            name = "NumberSquareThree",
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
                moveTo(92f, 80f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, 9.83f, 18.88f)
                lineToRelative(-18.34f, 26.2f)
                arcTo(40f, 40f, 0f, true, true, 95.43f, 176f)
                arcToRelative(12f, 12f, 0f, true, true, 17.14f, -16.79f)
                arcTo(16f, 16f, 0f, true, false, 124f, 132f)
                arcToRelative(12f, 12f, 0f, false, true, -9.83f, -18.88f)
                lineTo(129f, 92f)
                horizontalLineTo(104f)
                arcTo(12f, 12f, 0f, false, true, 92f, 80f)
                close()
            }
        }.build()
        return _NumberSquareThree!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareThree: ImageVector? = null
