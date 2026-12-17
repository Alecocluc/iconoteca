package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Pepper: ImageVector
    get() {
        if (_Pepper != null) {
            return _Pepper!!
        }
        _Pepper = ImageVector.Builder(
            name = "Pepper",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(163.79f, 44.14f)
                arcTo(36.06f, 36.06f, 0f, false, false, 128f, 12f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                arcToRelative(28f, 28f, 0f, false, true, 27.73f, 24.17f)
                arcTo(60.07f, 60.07f, 0f, false, false, 100f, 104f)
                curveToRelative(0f, 48.75f, -26.71f, 81.34f, -79.4f, 96.87f)
                arcToRelative(12f, 12f, 0f, false, false, 1.33f, 23.36f)
                arcTo(260.42f, 260.42f, 0f, false, false, 66.69f, 228f)
                arcToRelative(256.53f, 256.53f, 0f, false, false, 34.83f, -2.3f)
                curveToRelative(33.23f, -4.59f, 60.2f, -15.41f, 80.19f, -32.18f)
                curveTo(207.12f, 172.21f, 220f, 142.09f, 220f, 104f)
                arcTo(60.07f, 60.07f, 0f, false, false, 163.79f, 44.14f)
                close()
                moveTo(160f, 52f)
                arcToRelative(52.08f, 52.08f, 0f, false, true, 50.19f, 38.44f)
                lineTo(192f, 99.54f)
                lineTo(161.79f, 84.43f)
                arcToRelative(4f, 4f, 0f, false, false, -3.58f, 0f)
                lineTo(128f, 99.54f)
                lineToRelative(-18.19f, -9.1f)
                arcTo(52.08f, 52.08f, 0f, false, true, 160f, 52f)
                close()
                moveToRelative(16.57f, 135.39f)
                curveToRelative(-25.47f, 21.37f, -80.88f, 41.77f, -153.24f, 29f)
                arcToRelative(4f, 4f, 0f, false, true, -0.47f, -7.81f)
                curveTo(78.56f, 192.14f, 108f, 156f, 108f, 104f)
                arcToRelative(53.28f, 53.28f, 0f, false, true, 0.28f, -5.39f)
                lineToRelative(17.93f, 9f)
                arcToRelative(4f, 4f, 0f, false, false, 3.58f, 0f)
                lineTo(160f, 92.48f)
                lineToRelative(30.21f, 15.11f)
                arcToRelative(4f, 4f, 0f, false, false, 3.58f, 0f)
                lineToRelative(17.93f, -9f)
                arcTo(53.28f, 53.28f, 0f, false, true, 212f, 104f)
                curveTo(212f, 139.62f, 200.08f, 167.67f, 176.57f, 187.39f)
                close()
            }
        }.build()
        return _Pepper!!
    }

@Suppress("ObjectPropertyName")
private var _Pepper: ImageVector? = null
