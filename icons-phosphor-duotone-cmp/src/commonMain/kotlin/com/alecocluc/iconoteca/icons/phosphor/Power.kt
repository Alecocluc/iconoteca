package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Power: ImageVector
    get() {
        if (_Power != null) {
            return _Power!!
        }
        _Power = ImageVector.Builder(
            name = "Power",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 128f)
                arcToRelative(88f, 88f, 0f, true, true, -88f, -88f)
                arcTo(88f, 88f, 0f, false, true, 216f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 128f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(60.37f, -78.7f)
                arcToRelative(8f, 8f, 0f, false, false, -8.74f, 13.4f)
                curveTo(194.74f, 77.77f, 208f, 101.57f, 208f, 128f)
                arcToRelative(80f, 80f, 0f, false, true, -160f, 0f)
                curveToRelative(0f, -26.43f, 13.26f, -50.23f, 36.37f, -65.3f)
                arcToRelative(8f, 8f, 0f, false, false, -8.74f, -13.4f)
                curveTo(47.9f, 67.38f, 32f, 96.06f, 32f, 128f)
                arcToRelative(96f, 96f, 0f, false, false, 192f, 0f)
                curveTo(224f, 96.06f, 208.1f, 67.38f, 180.37f, 49.3f)
                close()
            }
        }.build()
        return _Power!!
    }

@Suppress("ObjectPropertyName")
private var _Power: ImageVector? = null
