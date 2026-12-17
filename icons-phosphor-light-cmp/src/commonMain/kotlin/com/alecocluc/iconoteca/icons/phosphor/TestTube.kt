package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TestTube: ImageVector
    get() {
        if (_TestTube != null) {
            return _TestTube!!
        }
        _TestTube = ImageVector.Builder(
            name = "TestTube",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236.24f, 87.76f)
                lineToRelative(-60f, -60f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 0f)
                lineTo(38.53f, 157f)
                arcTo(42.77f, 42.77f, 0f, true, false, 99f, 217.47f)
                lineTo(211.24f, 105.24f)
                lineToRelative(22.66f, -7.55f)
                arcToRelative(6f, 6f, 0f, false, false, 2.34f, -9.93f)
                close()
                moveTo(90.53f, 209f)
                arcTo(30.77f, 30.77f, 0f, true, true, 47f, 165.47f)
                lineToRelative(29.13f, -29.12f)
                curveToRelative(8.84f, -3.14f, 22.84f, -4.56f, 41.08f, 5f)
                curveToRelative(12.28f, 6.41f, 23.13f, 8.66f, 32.27f, 8.71f)
                close()
                moveTo(206.1f, 94.31f)
                arcToRelative(6f, 6f, 0f, false, false, -2.34f, 1.45f)
                lineToRelative(-39.9f, 39.89f)
                curveToRelative(-8.84f, 3.14f, -22.84f, 4.56f, -41.08f, -5f)
                curveTo(110.5f, 124.27f, 99.65f, 122f, 90.51f, 122f)
                lineTo(172f, 40.49f)
                lineToRelative(48.89f, 48.89f)
                close()
            }
        }.build()
        return _TestTube!!
    }

@Suppress("ObjectPropertyName")
private var _TestTube: ImageVector? = null
