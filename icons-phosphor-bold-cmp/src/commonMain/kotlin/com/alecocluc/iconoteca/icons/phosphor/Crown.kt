package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Crown: ImageVector
    get() {
        if (_Crown != null) {
            return _Crown!!
        }
        _Crown = ImageVector.Builder(
            name = "Crown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246.46f, 73.17f)
                arcToRelative(16f, 16f, 0f, false, false, -17.74f, -2.26f)
                lineToRelative(-46.9f, 23.38f)
                lineToRelative(-40f, -66.49f)
                arcToRelative(16.11f, 16.11f, 0f, false, false, -27.6f, 0f)
                lineToRelative(-40f, 66.49f)
                lineTo(27.31f, 70.92f)
                arcTo(16.1f, 16.1f, 0f, false, false, 4.82f, 90.35f)
                lineToRelative(37f, 113.35f)
                arcToRelative(12f, 12f, 0f, false, false, 17.51f, 6.61f)
                curveTo(59.57f, 210.17f, 84.39f, 196f, 128f, 196f)
                reflectiveCurveToRelative(68.43f, 14.19f, 68.62f, 14.3f)
                arcToRelative(12f, 12f, 0f, false, false, 17.57f, -6.58f)
                lineToRelative(37f, -113.29f)
                arcTo(16f, 16f, 0f, false, false, 246.46f, 73.17f)
                close()
                moveTo(195.53f, 183.52f)
                curveTo(182.18f, 178.4f, 159.2f, 172f, 128f, 172f)
                reflectiveCurveToRelative(-54.18f, 6.42f, -67.53f, 11.54f)
                lineToRelative(-27f, -82.71f)
                lineTo(70f, 119f)
                arcToRelative(16.18f, 16.18f, 0f, false, false, 21f, -6.11f)
                lineToRelative(37f, -61.49f)
                lineToRelative(37f, 61.5f)
                arcToRelative(16.18f, 16.18f, 0f, false, false, 21f, 6.1f)
                lineToRelative(36.52f, -18.2f)
                close()
                moveToRelative(-19.67f, -31f)
                arcTo(12f, 12f, 0f, false, true, 164f, 162.69f)
                arcToRelative(12.91f, 12.91f, 0f, false, true, -1.85f, -0.14f)
                arcToRelative(229.32f, 229.32f, 0f, false, false, -68.34f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -3.66f, -23.72f)
                arcToRelative(253.38f, 253.38f, 0f, false, true, 75.66f, 0f)
                arcTo(12f, 12f, 0f, false, true, 175.86f, 152.52f)
                close()
            }
        }.build()
        return _Crown!!
    }

@Suppress("ObjectPropertyName")
private var _Crown: ImageVector? = null
