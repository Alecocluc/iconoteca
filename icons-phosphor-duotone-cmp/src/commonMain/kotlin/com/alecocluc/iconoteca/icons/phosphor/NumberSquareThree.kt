package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NumberSquareThree: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 48f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(208f)
                arcTo(8f, 8f, 0f, false, true, 216f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveToRelative(0f, 176f)
                horizontalLineTo(48f)
                verticalLineTo(48f)
                horizontalLineTo(208f)
                verticalLineTo(208f)
                close()
                moveToRelative(-48f, -60f)
                arcToRelative(36f, 36f, 0f, false, true, -61.71f, 25.19f)
                arcTo(8f, 8f, 0f, true, true, 109.71f, 162f)
                arcTo(20f, 20f, 0f, true, false, 124f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, -6.55f, -12.59f)
                lineTo(136.63f, 88f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, 6.55f, 12.59f)
                lineToRelative(-21f, 30f)
                arcTo(36.07f, 36.07f, 0f, false, true, 160f, 148f)
                close()
            }
        }.build()
        return _NumberSquareThree!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareThree: ImageVector? = null
