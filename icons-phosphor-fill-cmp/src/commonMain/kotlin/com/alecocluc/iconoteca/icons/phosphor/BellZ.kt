package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.BellZ: ImageVector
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
                moveToRelative(16f, -64f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, -6.65f, -12.44f)
                lineTo(129.05f, 104f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 6.65f, 12.44f)
                lineTo(127f, 136f)
                horizontalLineToRelative(17f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
            }
        }.build()
        return _BellZ!!
    }

@Suppress("ObjectPropertyName")
private var _BellZ: ImageVector? = null
