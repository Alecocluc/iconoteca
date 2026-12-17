package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Car: ImageVector
    get() {
        if (_Car != null) {
            return _Car!!
        }
        _Car = ImageVector.Builder(
            name = "Car",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(184f, 184f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                close()
                moveTo(32f, 208f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(184f)
                horizontalLineTo(32f)
                close()
                moveTo(194.11f, 52.75f)
                arcTo(8f, 8f, 0f, false, false, 186.8f, 48f)
                horizontalLineTo(69.2f)
                arcToRelative(8f, 8f, 0f, false, false, -7.31f, 4.75f)
                lineTo(32f, 120f)
                horizontalLineTo(224f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 112f)
                horizontalLineTo(229.2f)
                lineTo(201.42f, 49.5f)
                arcTo(16f, 16f, 0f, false, false, 186.8f, 40f)
                horizontalLineTo(69.2f)
                arcToRelative(16f, 16f, 0f, false, false, -14.62f, 9.5f)
                lineTo(26.8f, 112f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(80f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(192f)
                horizontalLineToRelative(96f)
                verticalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(128f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(69.2f, 56f)
                horizontalLineTo(186.8f)
                lineToRelative(24.89f, 56f)
                horizontalLineTo(44.31f)
                close()
                moveTo(64f, 208f)
                horizontalLineTo(40f)
                verticalLineTo(192f)
                horizontalLineTo(64f)
                close()
                moveToRelative(128f, 0f)
                verticalLineTo(192f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(16f)
                close()
                moveToRelative(24f, -32f)
                horizontalLineTo(40f)
                verticalLineTo(128f)
                horizontalLineTo(216f)
                close()
                moveTo(56f, 152f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(64f)
                arcTo(8f, 8f, 0f, false, true, 56f, 152f)
                close()
                moveToRelative(112f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(176f)
                arcTo(8f, 8f, 0f, false, true, 168f, 152f)
                close()
            }
        }.build()
        return _Car!!
    }

@Suppress("ObjectPropertyName")
private var _Car: ImageVector? = null
