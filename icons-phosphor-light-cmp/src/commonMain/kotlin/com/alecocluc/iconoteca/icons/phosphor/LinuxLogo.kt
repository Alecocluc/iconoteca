package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.LinuxLogo: ImageVector
    get() {
        if (_LinuxLogo != null) {
            return _LinuxLogo!!
        }
        _LinuxLogo = ImageVector.Builder(
            name = "LinuxLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227.74f, 220.69f)
                arcToRelative(6f, 6f, 0f, false, true, -8.42f, -0.94f)
                curveTo(218f, 218.05f, 186f, 177.17f, 186f, 96f)
                arcTo(58f, 58f, 0f, false, false, 70f, 96f)
                curveToRelative(0f, 81.17f, -31.95f, 122.05f, -33.31f, 123.75f)
                arcToRelative(6f, 6f, 0f, false, true, -9.38f, -7.49f)
                curveTo(27.68f, 211.79f, 58f, 172.56f, 58f, 96f)
                arcToRelative(70f, 70f, 0f, false, true, 140f, 0f)
                curveToRelative(0f, 76.63f, 30.38f, 115.87f, 30.69f, 116.26f)
                arcTo(6f, 6f, 0f, false, true, 227.74f, 220.69f)
                close()
                moveTo(100f, 98f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 100f, 98f)
                close()
                moveToRelative(66f, 10f)
                arcToRelative(10f, 10f, 0f, true, false, -10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 166f, 108f)
                close()
                moveTo(98.69f, 138.63f)
                arcToRelative(6f, 6f, 0f, false, false, -5.37f, 10.74f)
                lineToRelative(32f, 16f)
                arcTo(6f, 6f, 0f, false, false, 128f, 166f)
                arcToRelative(6.07f, 6.07f, 0f, false, false, 2.69f, -0.63f)
                lineToRelative(32f, -16f)
                arcToRelative(6f, 6f, 0f, false, false, -5.37f, -10.74f)
                lineTo(128f, 153.29f)
                close()
                moveTo(128f, 186f)
                arcToRelative(52.07f, 52.07f, 0f, false, false, -45.24f, 27.08f)
                arcToRelative(6f, 6f, 0f, false, false, 10.49f, 5.84f)
                arcToRelative(39.33f, 39.33f, 0f, false, true, 69.51f, 0f)
                arcTo(6f, 6f, 0f, false, false, 168f, 222f)
                arcToRelative(5.89f, 5.89f, 0f, false, false, 2.91f, -0.76f)
                arcToRelative(6f, 6f, 0f, false, false, 2.33f, -8.16f)
                arcTo(52.09f, 52.09f, 0f, false, false, 128f, 186f)
                close()
            }
        }.build()
        return _LinuxLogo!!
    }

@Suppress("ObjectPropertyName")
private var _LinuxLogo: ImageVector? = null
