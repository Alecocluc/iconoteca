package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.GearFine: ImageVector
    get() {
        if (_GearFine != null) {
            return _GearFine!!
        }
        _GearFine = ImageVector.Builder(
            name = "GearFine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 120f)
                horizontalLineToRelative(-8.34f)
                arcToRelative(95.07f, 95.07f, 0f, false, false, -8.82f, -32.9f)
                lineToRelative(7.23f, -4.17f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -13.86f)
                lineToRelative(-7.25f, 4.19f)
                arcToRelative(97f, 97f, 0f, false, false, -24.08f, -24.08f)
                lineToRelative(4.19f, -7.25f)
                arcToRelative(8f, 8f, 0f, false, false, -13.86f, -8f)
                lineToRelative(-4.17f, 7.23f)
                arcTo(95.07f, 95.07f, 0f, false, false, 136f, 32.34f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(8.34f)
                arcToRelative(95.07f, 95.07f, 0f, false, false, -32.9f, 8.82f)
                lineToRelative(-4.17f, -7.23f)
                arcToRelative(8f, 8f, 0f, false, false, -13.86f, 8f)
                lineToRelative(4.19f, 7.25f)
                arcTo(97f, 97f, 0f, false, false, 49.18f, 73.26f)
                lineToRelative(-7.25f, -4.19f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 13.86f)
                lineToRelative(7.23f, 4.17f)
                arcTo(95.07f, 95.07f, 0f, false, false, 32.34f, 120f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8.34f)
                arcToRelative(95.07f, 95.07f, 0f, false, false, 8.82f, 32.9f)
                lineToRelative(-7.23f, 4.17f)
                arcToRelative(8f, 8f, 0f, false, false, 4f, 14.93f)
                arcToRelative(7.92f, 7.92f, 0f, false, false, 4f, -1.07f)
                lineToRelative(7.25f, -4.19f)
                arcToRelative(97f, 97f, 0f, false, false, 24.08f, 24.08f)
                lineToRelative(-4.19f, 7.25f)
                arcToRelative(8f, 8f, 0f, false, false, 13.86f, 8f)
                lineToRelative(4.17f, -7.23f)
                arcToRelative(95.07f, 95.07f, 0f, false, false, 32.9f, 8.82f)
                verticalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-8.34f)
                arcToRelative(95.07f, 95.07f, 0f, false, false, 32.9f, -8.82f)
                lineToRelative(4.17f, 7.23f)
                arcToRelative(8f, 8f, 0f, false, false, 13.86f, -8f)
                lineToRelative(-4.19f, -7.25f)
                arcToRelative(97f, 97f, 0f, false, false, 24.08f, -24.08f)
                lineToRelative(7.25f, 4.19f)
                arcTo(8f, 8f, 0f, false, false, 225f, 184f)
                arcToRelative(8f, 8f, 0f, false, false, -2.92f, -10.93f)
                lineToRelative(-7.23f, -4.17f)
                arcToRelative(95.07f, 95.07f, 0f, false, false, 8.82f, -32.9f)
                horizontalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(72f, 128f)
                arcTo(55.91f, 55.91f, 0f, false, true, 93.38f, 84f)
                lineToRelative(25.38f, 44f)
                lineTo(93.38f, 172f)
                arcTo(55.91f, 55.91f, 0f, false, true, 72f, 128f)
                close()
                moveToRelative(56f, 56f)
                arcToRelative(55.67f, 55.67f, 0f, false, true, -20.78f, -4f)
                lineToRelative(25.4f, -44f)
                horizontalLineToRelative(50.8f)
                arcTo(56.09f, 56.09f, 0f, false, true, 128f, 184f)
                close()
                moveToRelative(4.62f, -64f)
                lineToRelative(-25.4f, -44f)
                arcToRelative(56f, 56f, 0f, false, true, 76.2f, 44f)
                close()
            }
        }.build()
        return _GearFine!!
    }

@Suppress("ObjectPropertyName")
private var _GearFine: ImageVector? = null
