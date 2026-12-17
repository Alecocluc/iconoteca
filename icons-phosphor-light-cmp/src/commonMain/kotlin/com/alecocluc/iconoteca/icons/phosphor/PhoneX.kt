package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PhoneX: ImageVector
    get() {
        if (_PhoneX != null) {
            return _PhoneX!!
        }
        _PhoneX = ImageVector.Builder(
            name = "PhoneX",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(155.76f, 91.76f)
                lineTo(175.52f, 72f)
                lineTo(155.76f, 52.24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(184f, 63.51f)
                lineToRelative(19.76f, -19.75f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineTo(192.48f, 72f)
                lineToRelative(19.76f, 19.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(184f, 80.48f)
                lineToRelative(-19.76f, 19.76f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                close()
                moveToRelative(74.13f, 83.07f)
                arcTo(54.25f, 54.25f, 0f, false, true, 176f, 222f)
                curveTo(97.7f, 222f, 34f, 158.3f, 34f, 80f)
                arcTo(54.25f, 54.25f, 0f, false, true, 81.17f, 26.11f)
                arcToRelative(14f, 14f, 0f, false, true, 14.56f, 8.38f)
                lineToRelative(21.1f, 47.11f)
                arcToRelative(14f, 14f, 0f, false, true, -1.12f, 13.28f)
                arcToRelative(6f, 6f, 0f, false, true, -0.42f, 0.57f)
                lineTo(94.22f, 120.51f)
                arcToRelative(1.89f, 1.89f, 0f, false, false, 0f, 1.67f)
                curveToRelative(7.66f, 15.68f, 24.1f, 32f, 40f, 39.65f)
                arcToRelative(1.88f, 1.88f, 0f, false, false, 1.68f, -0.06f)
                lineToRelative(24.69f, -21f)
                arcToRelative(4.81f, 4.81f, 0f, false, true, 0.56f, -0.42f)
                arcToRelative(14f, 14f, 0f, false, true, 13.28f, -1.22f)
                lineToRelative(47.24f, 21.17f)
                arcTo(14f, 14f, 0f, false, true, 229.89f, 174.83f)
                close()
                moveTo(218f, 173.32f)
                arcToRelative(2f, 2f, 0f, false, false, -1.21f, -2f)
                lineToRelative(-47.25f, -21.17f)
                arcToRelative(1.92f, 1.92f, 0f, false, false, -1.6f, 0.1f)
                lineToRelative(-24.68f, 21f)
                curveToRelative(-0.18f, 0.15f, -0.37f, 0.29f, -0.56f, 0.42f)
                arcToRelative(14f, 14f, 0f, false, true, -13.77f, 1f)
                curveToRelative(-18.36f, -8.87f, -36.66f, -27f, -45.53f, -45.19f)
                arcToRelative(14f, 14f, 0f, false, true, 0.91f, -13.73f)
                arcToRelative(4.73f, 4.73f, 0f, false, true, 0.43f, -0.57f)
                lineToRelative(21.06f, -25.06f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -1.67f)
                lineTo(84.74f, 39.31f)
                arcTo(2f, 2f, 0f, false, false, 82.9f, 38f)
                horizontalLineToRelative(-0.23f)
                arcTo(42.24f, 42.24f, 0f, false, false, 46f, 80f)
                curveToRelative(0f, 71.68f, 58.32f, 130f, 130f, 130f)
                arcTo(42.24f, 42.24f, 0f, false, false, 218f, 173.32f)
                close()
            }
        }.build()
        return _PhoneX!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneX: ImageVector? = null
