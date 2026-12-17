package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Heart: ImageVector
    get() {
        if (_Heart != null) {
            return _Heart!!
        }
        _Heart = ImageVector.Builder(
            name = "Heart",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(178f, 28f)
                curveToRelative(-20.09f, 0f, -37.92f, 7.93f, -50f, 21.56f)
                curveTo(115.92f, 35.93f, 98.09f, 28f, 78f, 28f)
                arcTo(66.08f, 66.08f, 0f, false, false, 12f, 94f)
                curveToRelative(0f, 72.34f, 105.81f, 130.14f, 110.31f, 132.57f)
                arcToRelative(12f, 12f, 0f, false, false, 11.38f, 0f)
                curveTo(138.19f, 224.14f, 244f, 166.34f, 244f, 94f)
                arcTo(66.08f, 66.08f, 0f, false, false, 178f, 28f)
                close()
                moveToRelative(-5.49f, 142.36f)
                arcTo(328.69f, 328.69f, 0f, false, true, 128f, 202.16f)
                arcToRelative(328.69f, 328.69f, 0f, false, true, -44.51f, -31.8f)
                curveTo(61.82f, 151.77f, 36f, 123.42f, 36f, 94f)
                arcTo(42f, 42f, 0f, false, true, 78f, 52f)
                curveToRelative(17.8f, 0f, 32.7f, 9.4f, 38.89f, 24.54f)
                arcToRelative(12f, 12f, 0f, false, false, 22.22f, 0f)
                curveTo(145.3f, 61.4f, 160.2f, 52f, 178f, 52f)
                arcToRelative(42f, 42f, 0f, false, true, 42f, 42f)
                curveTo(220f, 123.42f, 194.18f, 151.77f, 172.51f, 170.36f)
                close()
            }
        }.build()
        return _Heart!!
    }

@Suppress("ObjectPropertyName")
private var _Heart: ImageVector? = null
