package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NumberSquareNine: ImageVector
    get() {
        if (_NumberSquareNine != null) {
            return _NumberSquareNine!!
        }
        _NumberSquareNine = ImageVector.Builder(
            name = "NumberSquareNine",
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
                moveTo(146f, 76.82f)
                arcTo(36f, 36f, 0f, true, false, 127.94f, 144f)
                quadToRelative(0.94f, 0f, 1.89f, -0.06f)
                lineToRelative(-16.7f, 28f)
                arcToRelative(8f, 8f, 0f, false, false, 2.77f, 11f)
                arcToRelative(8f, 8f, 0f, false, false, 11f, -2.77f)
                lineToRelative(32.24f, -54f)
                lineToRelative(0.07f, -0.1f)
                horizontalLineToRelative(0f)
                arcTo(36.05f, 36.05f, 0f, false, false, 146f, 76.82f)
                close()
                moveTo(145.33f, 118f)
                lineToRelative(0f, 0f)
                arcTo(20f, 20f, 0f, true, true, 138f, 90.68f)
                arcTo(20f, 20f, 0f, false, true, 145.31f, 118f)
                close()
            }
        }.build()
        return _NumberSquareNine!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareNine: ImageVector? = null
