package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Bell: ImageVector
    get() {
        if (_Bell != null) {
            return _Bell!!
        }
        _Bell = ImageVector.Builder(
            name = "Bell",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 192f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -6.88f, -12f)
                curveTo(47.71f, 168.6f, 56f, 139.81f, 56f, 104f)
                arcToRelative(72f, 72f, 0f, false, true, 144f, 0f)
                curveToRelative(0f, 35.82f, 8.3f, 64.6f, 14.9f, 76f)
                arcTo(8f, 8f, 0f, false, true, 208f, 192f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.8f, 175.94f)
                curveTo(216.25f, 166.38f, 208f, 139.33f, 208f, 104f)
                arcToRelative(80f, 80f, 0f, true, false, -160f, 0f)
                curveToRelative(0f, 35.34f, -8.26f, 62.38f, -13.81f, 71.94f)
                arcTo(16f, 16f, 0f, false, false, 48f, 200f)
                horizontalLineTo(88.81f)
                arcToRelative(40f, 40f, 0f, false, false, 78.38f, 0f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 13.8f, -24.06f)
                close()
                moveTo(128f, 216f)
                arcToRelative(24f, 24f, 0f, false, true, -22.62f, -16f)
                horizontalLineToRelative(45.24f)
                arcTo(24f, 24f, 0f, false, true, 128f, 216f)
                close()
                moveTo(48f, 184f)
                curveToRelative(7.7f, -13.24f, 16f, -43.92f, 16f, -80f)
                arcToRelative(64f, 64f, 0f, true, true, 128f, 0f)
                curveToRelative(0f, 36.05f, 8.28f, 66.73f, 16f, 80f)
                close()
            }
        }.build()
        return _Bell!!
    }

@Suppress("ObjectPropertyName")
private var _Bell: ImageVector? = null
