package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberSquareThree: ImageVector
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
                moveToRelative(-52f, -60f)
                arcToRelative(34f, 34f, 0f, false, true, -58.29f, 23.79f)
                arcToRelative(6f, 6f, 0f, false, true, 8.58f, -8.39f)
                arcTo(22f, 22f, 0f, true, false, 124f, 126f)
                arcToRelative(6f, 6f, 0f, false, true, -4.92f, -9.44f)
                lineTo(140.48f, 86f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, true, 4.92f, 9.44f)
                lineToRelative(-22.53f, 32.18f)
                arcTo(34.06f, 34.06f, 0f, false, true, 158f, 148f)
                close()
            }
        }.build()
        return _NumberSquareThree!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareThree: ImageVector? = null
