package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CarSimple: ImageVector
    get() {
        if (_CarSimple != null) {
            return _CarSimple!!
        }
        _CarSimple = ImageVector.Builder(
            name = "CarSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 120f)
                horizontalLineTo(32f)
                lineTo(61.89f, 52.75f)
                arcTo(8f, 8f, 0f, false, true, 69.2f, 48f)
                horizontalLineTo(186.8f)
                arcToRelative(8f, 8f, 0f, false, true, 7.31f, 4.75f)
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
                moveTo(216f, 208f)
                horizontalLineTo(192f)
                verticalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(24f)
                horizontalLineTo(40f)
                verticalLineTo(128f)
                horizontalLineTo(216f)
                close()
            }
        }.build()
        return _CarSimple!!
    }

@Suppress("ObjectPropertyName")
private var _CarSimple: ImageVector? = null
