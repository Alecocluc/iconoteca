package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HandSwipeLeft: ImageVector
    get() {
        if (_HandSwipeLeft != null) {
            return _HandSwipeLeft!!
        }
        _HandSwipeLeft = ImageVector.Builder(
            name = "HandSwipeLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(206f, 140f)
                verticalLineToRelative(36f)
                curveToRelative(0f, 25.13f, -8.28f, 42f, -8.64f, 42.68f)
                arcToRelative(6f, 6f, 0f, true, true, -10.73f, -5.36f)
                curveToRelative(0.07f, -0.14f, 7.37f, -15.19f, 7.37f, -37.32f)
                verticalLineTo(140f)
                arcToRelative(14f, 14f, 0f, false, false, -28f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(124f)
                arcToRelative(14f, 14f, 0f, false, false, -28f, 0f)
                verticalLineToRelative(12f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(68f)
                arcToRelative(14f, 14f, 0f, false, false, -28f, 0f)
                verticalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, true, -11.09f, 3.17f)
                lineToRelative(-18.68f, -30f)
                arcToRelative(1f, 1f, 0f, false, true, -0.1f, -0.17f)
                arcToRelative(14f, 14f, 0f, false, false, -24.25f, 14f)
                lineToRelative(29.29f, 50f)
                arcTo(6f, 6f, 0f, true, true, 50.81f, 219f)
                lineTo(21.49f, 169f)
                arcToRelative(26f, 26f, 0f, false, true, 45f, -26.13f)
                lineTo(74f, 155f)
                verticalLineTo(68f)
                arcToRelative(26f, 26f, 0f, false, true, 52f, 0f)
                verticalLineToRelative(34.1f)
                arcToRelative(26f, 26f, 0f, false, true, 39.42f, 16.39f)
                arcTo(26f, 26f, 0f, false, true, 206f, 140f)
                close()
                moveToRelative(34f, -90f)
                horizontalLineTo(182.48f)
                lineToRelative(21.76f, -21.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.49f, -8.48f)
                lineToRelative(-32f, 32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 8.48f)
                lineToRelative(32f, 32f)
                arcToRelative(6f, 6f, 0f, false, false, 8.49f, -8.48f)
                lineTo(182.48f, 62f)
                horizontalLineTo(240f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
            }
        }.build()
        return _HandSwipeLeft!!
    }

@Suppress("ObjectPropertyName")
private var _HandSwipeLeft: ImageVector? = null
