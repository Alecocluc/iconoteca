package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowSquareIn: ImageVector
    get() {
        if (_ArrowSquareIn != null) {
            return _ArrowSquareIn!!
        }
        _ArrowSquareIn = ImageVector.Builder(
            name = "ArrowSquareIn",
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
                verticalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(80f)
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
                moveTo(128f, 136f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(155.32f)
                lineTo(45.66f, 221.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(100.68f, 144f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(64f)
                arcTo(8f, 8f, 0f, false, true, 128f, 136f)
                close()
                moveTo(208f, 32f)
                horizontalLineTo(80f)
                arcTo(16f, 16f, 0f, false, false, 64f, 48f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(48f)
                horizontalLineTo(208f)
                verticalLineTo(176f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
            }
        }.build()
        return _ArrowSquareIn!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSquareIn: ImageVector? = null
