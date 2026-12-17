package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Jeep: ImageVector
    get() {
        if (_Jeep != null) {
            return _Jeep!!
        }
        _Jeep = ImageVector.Builder(
            name = "Jeep",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 104f)
                horizontalLineTo(32f)
                lineTo(42.65f, 54.32f)
                arcTo(8f, 8f, 0f, false, true, 50.47f, 48f)
                horizontalLineTo(205.53f)
                arcToRelative(8f, 8f, 0f, false, true, 7.82f, 6.32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 96f)
                horizontalLineToRelative(-9.53f)
                lineToRelative(-9.29f, -43.35f)
                arcTo(16.08f, 16.08f, 0f, false, false, 205.53f, 40f)
                horizontalLineTo(50.47f)
                arcTo(16.08f, 16.08f, 0f, false, false, 34.82f, 52.65f)
                lineTo(25.53f, 96f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(96f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(184f)
                horizontalLineToRelative(96f)
                verticalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(112f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(50.47f, 56f)
                horizontalLineTo(205.53f)
                lineToRelative(8.57f, 40f)
                horizontalLineTo(41.9f)
                close()
                moveTo(64f, 208f)
                horizontalLineTo(40f)
                verticalLineTo(184f)
                horizontalLineTo(64f)
                close()
                moveToRelative(128f, 0f)
                verticalLineTo(184f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(24f)
                close()
                moveToRelative(24f, -40f)
                horizontalLineTo(152f)
                verticalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(32f)
                horizontalLineTo(120f)
                verticalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(32f)
                horizontalLineTo(40f)
                verticalLineTo(112f)
                horizontalLineTo(216f)
                close()
                moveTo(56f, 140f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 56f, 140f)
                close()
                moveToRelative(120f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 176f, 140f)
                close()
            }
        }.build()
        return _Jeep!!
    }

@Suppress("ObjectPropertyName")
private var _Jeep: ImageVector? = null
