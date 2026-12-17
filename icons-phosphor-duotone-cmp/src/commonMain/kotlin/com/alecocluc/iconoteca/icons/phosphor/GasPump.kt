package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GasPump: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(168f, 56f)
                verticalLineTo(216f)
                horizontalLineTo(56f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 72f, 40f)
                horizontalLineToRelative(80f)
                arcTo(16f, 16f, 0f, false, true, 168f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(241f, 69.66f)
                lineTo(221.66f, 50.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineTo(229.66f, 81f)
                arcTo(8f, 8f, 0f, false, true, 232f, 86.63f)
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(128f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, -24f)
                horizontalLineTo(176f)
                verticalLineTo(56f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, -24f)
                horizontalLineTo(72f)
                arcTo(24f, 24f, 0f, false, false, 48f, 56f)
                verticalLineTo(208f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(176f)
                verticalLineTo(120f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(40f)
                arcToRelative(24f, 24f, 0f, false, false, 48f, 0f)
                verticalLineTo(86.63f)
                arcTo(23.85f, 23.85f, 0f, false, false, 241f, 69.66f)
                close()
                moveTo(64f, 208f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineTo(208f)
                close()
                moveToRelative(80f, -96f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, true, 144f, 112f)
                close()
            }
        }.build()
        return _GasPump!!
    }

@Suppress("ObjectPropertyName")
private var _GasPump: ImageVector? = null
