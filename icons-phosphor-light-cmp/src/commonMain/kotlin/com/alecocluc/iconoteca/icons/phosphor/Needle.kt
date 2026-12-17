package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Needle: ImageVector
    get() {
        if (_Needle != null) {
            return _Needle!!
        }
        _Needle = ImageVector.Builder(
            name = "Needle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188.24f, 67.76f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-16f, 16f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(16f, -16f)
                arcTo(6f, 6f, 0f, false, true, 188.24f, 67.76f)
                close()
                moveTo(222f, 72f)
                arcToRelative(37.74f, 37.74f, 0f, false, true, -11.13f, 26.87f)
                lineToRelative(-24f, 24f)
                arcToRelative(6f, 6f, 0f, false, true, -3.23f, 1.67f)
                curveToRelative(-52.14f, 9f, -138.53f, 94.84f, -139.4f, 95.7f)
                arcToRelative(5.81f, 5.81f, 0f, false, true, -1.82f, 1.25f)
                horizontalLineToRelative(0f)
                arcTo(6.12f, 6.12f, 0f, false, true, 40f, 222f)
                arcToRelative(6f, 6f, 0f, false, true, -4.24f, -10.24f)
                horizontalLineToRelative(0f)
                curveToRelative(1.4f, -1.41f, 86.78f, -87.44f, 95.69f, -139.39f)
                arcToRelative(6f, 6f, 0f, false, true, 1.67f, -3.23f)
                lineToRelative(24f, -24f)
                arcTo(38f, 38f, 0f, false, true, 222f, 72f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(26f, 26f, 0f, false, false, -44.38f, -18.38f)
                lineTo(142.93f, 76.3f)
                curveToRelative(-4.14f, 20.79f, -18.62f, 47.61f, -43.13f, 79.9f)
                curveToRelative(32.29f, -24.51f, 59.11f, -39f, 79.9f, -43.13f)
                lineToRelative(22.68f, -22.69f)
                arcTo(25.79f, 25.79f, 0f, false, false, 210f, 72f)
                close()
            }
        }.build()
        return _Needle!!
    }

@Suppress("ObjectPropertyName")
private var _Needle: ImageVector? = null
