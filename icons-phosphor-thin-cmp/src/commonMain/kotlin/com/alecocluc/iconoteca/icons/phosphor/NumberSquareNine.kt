package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberSquareNine: ImageVector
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
                moveTo(144f, 80.29f)
                arcToRelative(32f, 32f, 0f, true, false, -6.23f, 58.16f)
                lineTo(116.57f, 174f)
                arcToRelative(4f, 4f, 0f, false, false, 1.38f, 5.48f)
                arcToRelative(3.92f, 3.92f, 0f, false, false, 2f, 0.57f)
                arcToRelative(4f, 4f, 0f, false, false, 3.43f, -1.95f)
                lineTo(155.71f, 124f)
                arcTo(32f, 32f, 0f, false, false, 144f, 80.29f)
                close()
                moveTo(148.8f, 120f)
                lineToRelative(-0.06f, 0.09f)
                arcToRelative(22.62f, 22.62f, 0f, true, true, 0.06f, -0.09f)
                close()
            }
        }.build()
        return _NumberSquareNine!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareNine: ImageVector? = null
