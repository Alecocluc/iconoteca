package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CrownSimple: ImageVector
    get() {
        if (_CrownSimple != null) {
            return _CrownSimple!!
        }
        _CrownSimple = ImageVector.Builder(
            name = "CrownSimple",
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
                arcToRelative(16.19f, 16.19f, 0f, false, false, 21f, -6.11f)
                lineToRelative(37f, -61.49f)
                lineToRelative(37f, 61.5f)
                arcToRelative(16.18f, 16.18f, 0f, false, false, 21f, 6.1f)
                lineToRelative(36.52f, -18.2f)
                close()
            }
        }.build()
        return _CrownSimple!!
    }

@Suppress("ObjectPropertyName")
private var _CrownSimple: ImageVector? = null
