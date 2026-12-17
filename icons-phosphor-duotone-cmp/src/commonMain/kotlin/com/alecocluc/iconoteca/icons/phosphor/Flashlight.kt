package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Flashlight: ImageVector
    get() {
        if (_Flashlight != null) {
            return _Flashlight!!
        }
        _Flashlight = ImageVector.Builder(
            name = "Flashlight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 64f)
                verticalLineTo(77.33f)
                arcToRelative(8f, 8f, 0f, false, true, -1.6f, 4.8f)
                lineToRelative(-20.8f, 27.74f)
                arcToRelative(8f, 8f, 0f, false, false, -1.6f, 4.8f)
                verticalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(114.67f)
                arcToRelative(8f, 8f, 0f, false, false, -1.6f, -4.8f)
                lineTo(65.6f, 82.13f)
                arcToRelative(8f, 8f, 0f, false, true, -1.6f, -4.8f)
                verticalLineTo(64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 16f)
                horizontalLineTo(72f)
                arcTo(16f, 16f, 0f, false, false, 56f, 32f)
                verticalLineTo(77.33f)
                arcToRelative(16.12f, 16.12f, 0f, false, false, 3.2f, 9.6f)
                lineTo(80f, 114.67f)
                verticalLineTo(224f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(114.67f)
                lineToRelative(20.8f, -27.74f)
                arcToRelative(16.12f, 16.12f, 0f, false, false, 3.2f, -9.6f)
                verticalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 184f, 16f)
                close()
                moveTo(72f, 32f)
                horizontalLineTo(184f)
                verticalLineTo(56f)
                horizontalLineTo(72f)
                verticalLineTo(32f)
                close()
                moveToRelative(91.2f, 73.07f)
                arcToRelative(16.12f, 16.12f, 0f, false, false, -3.2f, 9.6f)
                verticalLineTo(224f)
                horizontalLineTo(96f)
                verticalLineTo(114.67f)
                arcToRelative(16.12f, 16.12f, 0f, false, false, -3.2f, -9.6f)
                lineTo(72f, 77.33f)
                verticalLineTo(72f)
                horizontalLineTo(184f)
                verticalLineToRelative(5.33f)
                close()
                moveTo(136f, 120f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _Flashlight!!
    }

@Suppress("ObjectPropertyName")
private var _Flashlight: ImageVector? = null
