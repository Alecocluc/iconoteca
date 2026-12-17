package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GasPump: ImageVector
    get() {
        if (_GasPump != null) {
            return _GasPump!!
        }
        _GasPump = ImageVector.Builder(
            name = "GasPump",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238.14f, 72.49f)
                lineTo(218.83f, 53.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineToRelative(19.32f, 19.31f)
                arcTo(12f, 12f, 0f, false, true, 236f, 86.63f)
                verticalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(128f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(172f)
                verticalLineTo(56f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(72f)
                arcTo(20f, 20f, 0f, false, false, 52f, 56f)
                verticalLineTo(212f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(172f)
                verticalLineTo(116f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(40f)
                arcToRelative(20f, 20f, 0f, false, false, 40f, 0f)
                verticalLineTo(86.63f)
                arcTo(19.85f, 19.85f, 0f, false, false, 238.14f, 72.49f)
                close()
                moveTo(60f, 212f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, true, 72f, 44f)
                horizontalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineTo(212f)
                close()
                moveToRelative(80f, -100f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(48f)
                arcTo(4f, 4f, 0f, false, true, 140f, 112f)
                close()
            }
        }.build()
        return _GasPump!!
    }

@Suppress("ObjectPropertyName")
private var _GasPump: ImageVector? = null
