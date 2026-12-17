package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Stool: ImageVector
    get() {
        if (_Stool != null) {
            return _Stool!!
        }
        _Stool = ImageVector.Builder(
            name = "Stool",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 40f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(184f)
                arcTo(8f, 8f, 0f, false, true, 192f, 40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 64f)
                verticalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(72f)
                arcTo(16f, 16f, 0f, false, false, 56f, 40f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 72f, 80f)
                horizontalLineToRelative(6.64f)
                lineTo(56.1f, 222.75f)
                arcToRelative(8f, 8f, 0f, false, false, 6.65f, 9.15f)
                arcTo(7.82f, 7.82f, 0f, false, false, 64f, 232f)
                arcToRelative(8f, 8f, 0f, false, false, 7.89f, -6.75f)
                lineTo(79.68f, 176f)
                horizontalLineToRelative(96.64f)
                lineToRelative(7.78f, 49.25f)
                arcTo(8f, 8f, 0f, false, false, 192f, 232f)
                arcToRelative(7.82f, 7.82f, 0f, false, false, 1.26f, -0.1f)
                arcToRelative(8f, 8f, 0f, false, false, 6.65f, -9.15f)
                lineTo(177.36f, 80f)
                horizontalLineTo(184f)
                arcTo(16f, 16f, 0f, false, false, 200f, 64f)
                close()
                moveTo(72f, 40f)
                horizontalLineTo(184f)
                verticalLineTo(64f)
                horizontalLineTo(72f)
                close()
                moveTo(173.79f, 160f)
                horizontalLineTo(82.21f)
                lineTo(94.84f, 80f)
                horizontalLineToRelative(66.32f)
                close()
            }
        }.build()
        return _Stool!!
    }

@Suppress("ObjectPropertyName")
private var _Stool: ImageVector? = null
