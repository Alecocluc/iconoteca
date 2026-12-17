package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Placeholder: ImageVector
    get() {
        if (_Placeholder != null) {
            return _Placeholder!!
        }
        _Placeholder = ImageVector.Builder(
            name = "Placeholder",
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
                moveTo(224f, 48f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(48f)
                arcToRelative(15.91f, 15.91f, 0f, false, false, -10.66f, 4.1f)
                arcToRelative(9.08f, 9.08f, 0f, false, false, -1.24f, 1.24f)
                arcTo(15.91f, 15.91f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(15.91f, 15.91f, 0f, false, false, 10.66f, -4.1f)
                arcToRelative(7.35f, 7.35f, 0f, false, false, 0.65f, -0.59f)
                arcToRelative(6f, 6f, 0f, false, false, 0.58f, -0.65f)
                arcTo(15.87f, 15.87f, 0f, false, false, 224f, 208f)
                close()
                moveTo(208f, 196.7f)
                lineTo(59.31f, 48f)
                horizontalLineTo(208f)
                close()
                moveTo(48f, 59.31f)
                lineTo(196.69f, 208f)
                horizontalLineTo(48f)
                close()
            }
        }.build()
        return _Placeholder!!
    }

@Suppress("ObjectPropertyName")
private var _Placeholder: ImageVector? = null
