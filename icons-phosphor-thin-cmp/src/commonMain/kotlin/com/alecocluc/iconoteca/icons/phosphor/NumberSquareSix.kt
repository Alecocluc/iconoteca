package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberSquareSix: ImageVector
    get() {
        if (_NumberSquareSix != null) {
            return _NumberSquareSix!!
        }
        _NumberSquareSix = ImageVector.Builder(
            name = "NumberSquareSix",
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
                moveToRelative(-84f, -92f)
                arcToRelative(32.08f, 32.08f, 0f, false, false, -9.75f, 1.52f)
                lineToRelative(21.18f, -35.47f)
                arcToRelative(4f, 4f, 0f, false, false, -6.86f, -4.1f)
                lineToRelative(-32.24f, 54f)
                arcTo(32f, 32f, 0f, true, false, 128f, 116f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 128f, 172f)
                close()
            }
        }.build()
        return _NumberSquareSix!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareSix: ImageVector? = null
