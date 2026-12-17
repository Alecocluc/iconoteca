package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Key: ImageVector
    get() {
        if (_Key != null) {
            return _Key!!
        }
        _Key = ImageVector.Builder(
            name = "Key",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 96f)
                arcToRelative(72f, 72f, 0f, false, true, -98.83f, 66.83f)
                horizontalLineToRelative(0f)
                lineTo(120f, 176f)
                horizontalLineTo(96f)
                verticalLineToRelative(24f)
                horizontalLineTo(72f)
                verticalLineToRelative(24f)
                horizontalLineTo(32f)
                verticalLineTo(184f)
                lineToRelative(61.17f, -61.17f)
                horizontalLineToRelative(0f)
                arcTo(72f, 72f, 0f, true, true, 232f, 96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 16f)
                arcTo(80.07f, 80.07f, 0f, false, false, 83.91f, 120.78f)
                lineTo(26.34f, 178.34f)
                arcTo(8f, 8f, 0f, false, false, 24f, 184f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(208f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(184f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -2.34f)
                lineToRelative(9.56f, -9.57f)
                arcTo(80f, 80f, 0f, true, false, 160f, 16f)
                close()
                moveToRelative(0f, 144f)
                arcToRelative(63.7f, 63.7f, 0f, false, true, -23.65f, -4.51f)
                arcToRelative(8f, 8f, 0f, false, false, -8.84f, 1.68f)
                lineTo(116.69f, 168f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(16f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(16f)
                horizontalLineTo(40f)
                verticalLineTo(187.31f)
                lineToRelative(58.83f, -58.82f)
                arcToRelative(8f, 8f, 0f, false, false, 1.68f, -8.84f)
                arcTo(64f, 64f, 0f, true, true, 160f, 160f)
                close()
                moveToRelative(32f, -84f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 192f, 76f)
                close()
            }
        }.build()
        return _Key!!
    }

@Suppress("ObjectPropertyName")
private var _Key: ImageVector? = null
