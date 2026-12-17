package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.BellZ: ImageVector
    get() {
        if (_BellZ != null) {
            return _BellZ!!
        }
        _BellZ = ImageVector.Builder(
            name = "BellZ",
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
                moveTo(152f, 144f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, -6.65f, -12.44f)
                lineTo(129.05f, 104f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 6.65f, 12.44f)
                lineTo(127f, 136f)
                horizontalLineToRelative(17f)
                arcTo(8f, 8f, 0f, false, true, 152f, 144f)
                close()
                moveToRelative(69.84f, 48f)
                arcTo(15.8f, 15.8f, 0f, false, true, 208f, 200f)
                horizontalLineTo(167.19f)
                arcToRelative(40f, 40f, 0f, false, true, -78.38f, 0f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -13.8f, -24.06f)
                curveTo(39.75f, 166.38f, 48f, 139.34f, 48f, 104f)
                arcToRelative(80f, 80f, 0f, true, true, 160f, 0f)
                curveToRelative(0f, 35.33f, 8.26f, 62.38f, 13.81f, 71.94f)
                arcTo(15.89f, 15.89f, 0f, false, true, 221.84f, 192f)
                close()
                moveToRelative(-71.22f, 8f)
                horizontalLineTo(105.38f)
                arcToRelative(24f, 24f, 0f, false, false, 45.24f, 0f)
                close()
                moveTo(208f, 184f)
                curveToRelative(-7.73f, -13.27f, -16f, -43.95f, -16f, -80f)
                arcToRelative(64f, 64f, 0f, true, false, -128f, 0f)
                curveToRelative(0f, 36.06f, -8.28f, 66.74f, -16f, 80f)
                close()
            }
        }.build()
        return _BellZ!!
    }

@Suppress("ObjectPropertyName")
private var _BellZ: ImageVector? = null
