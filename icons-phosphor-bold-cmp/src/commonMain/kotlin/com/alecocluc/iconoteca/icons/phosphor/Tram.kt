package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Tram: ImageVector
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
            ) {
                moveTo(184f, 44f)
                horizontalLineTo(140f)
                verticalLineTo(28f)
                horizontalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(28f)
                verticalLineTo(44f)
                horizontalLineTo(72f)
                arcTo(36f, 36f, 0f, false, false, 36f, 80f)
                verticalLineTo(184f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, 36f)
                lineToRelative(-9.6f, 12.8f)
                arcToRelative(12f, 12f, 0f, true, false, 19.2f, 14.4f)
                lineTo(102f, 220f)
                horizontalLineToRelative(52f)
                lineToRelative(20.4f, 27.2f)
                arcToRelative(12f, 12f, 0f, false, false, 19.2f, -14.4f)
                lineTo(184f, 220f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, -36f)
                verticalLineTo(80f)
                arcTo(36f, 36f, 0f, false, false, 184f, 44f)
                close()
                moveTo(72f, 68f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(36f)
                horizontalLineTo(60f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, true, 72f, 68f)
                close()
                moveTo(184f, 196f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(140f)
                horizontalLineTo(196f)
                verticalLineToRelative(44f)
                arcTo(12f, 12f, 0f, false, true, 184f, 196f)
                close()
                moveToRelative(-80f, -28f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 104f, 168f)
                close()
                moveToRelative(80f, 0f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 184f, 168f)
                close()
            }
        }.build()
        return _Tram!!
    }

@Suppress("ObjectPropertyName")
private var _Tram: ImageVector? = null
