package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Tram: ImageVector
    get() {
        if (_Tram != null) {
            return _Tram!!
        }
        _Tram = ImageVector.Builder(
            name = "Tram",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 80f)
                verticalLineToRelative(48f)
                horizontalLineTo(48f)
                verticalLineTo(80f)
                arcTo(24f, 24f, 0f, false, true, 72f, 56f)
                horizontalLineTo(184f)
                arcTo(24f, 24f, 0f, false, true, 208f, 80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 48f)
                horizontalLineTo(136f)
                verticalLineTo(24f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(32f)
                verticalLineTo(48f)
                horizontalLineTo(72f)
                arcTo(32f, 32f, 0f, false, false, 40f, 80f)
                verticalLineTo(184f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, 32f)
                horizontalLineToRelative(8f)
                lineTo(65.6f, 235.2f)
                arcToRelative(8f, 8f, 0f, true, false, 12.8f, 9.6f)
                lineTo(100f, 216f)
                horizontalLineToRelative(56f)
                lineToRelative(21.6f, 28.8f)
                arcToRelative(8f, 8f, 0f, true, false, 12.8f, -9.6f)
                lineTo(176f, 216f)
                horizontalLineToRelative(8f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, -32f)
                verticalLineTo(80f)
                arcTo(32f, 32f, 0f, false, false, 184f, 48f)
                close()
                moveTo(72f, 64f)
                horizontalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(40f)
                horizontalLineTo(56f)
                verticalLineTo(80f)
                arcTo(16f, 16f, 0f, false, true, 72f, 64f)
                close()
                moveTo(184f, 200f)
                horizontalLineTo(72f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(136f)
                horizontalLineTo(200f)
                verticalLineToRelative(48f)
                arcTo(16f, 16f, 0f, false, true, 184f, 200f)
                close()
                moveTo(96f, 172f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 96f, 172f)
                close()
                moveToRelative(88f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 184f, 172f)
                close()
            }
        }.build()
        return _Tram!!
    }

@Suppress("ObjectPropertyName")
private var _Tram: ImageVector? = null
