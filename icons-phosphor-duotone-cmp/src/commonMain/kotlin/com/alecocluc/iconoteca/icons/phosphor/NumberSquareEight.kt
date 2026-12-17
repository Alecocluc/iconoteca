package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NumberSquareEight: ImageVector
    get() {
        if (_NumberSquareEight != null) {
            return _NumberSquareEight!!
        }
        _NumberSquareEight = ImageVector.Builder(
            name = "NumberSquareEight",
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
                moveToRelative(-58.19f, -84.61f)
                arcToRelative(32f, 32f, 0f, true, false, -43.62f, 0f)
                arcToRelative(36f, 36f, 0f, true, false, 43.62f, 0f)
                close()
                moveTo(112f, 100f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 112f, 100f)
                close()
                moveToRelative(16f, 72f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 172f)
                close()
            }
        }.build()
        return _NumberSquareEight!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareEight: ImageVector? = null
