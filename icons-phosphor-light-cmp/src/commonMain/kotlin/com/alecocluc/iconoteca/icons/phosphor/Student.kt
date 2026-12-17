package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Student: ImageVector
    get() {
        if (_Student != null) {
            return _Student!!
        }
        _Student = ImageVector.Builder(
            name = "Student",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(225.9f, 58.31f)
                lineToRelative(-96f, -32f)
                arcToRelative(6f, 6f, 0f, false, false, -3.8f, 0f)
                lineToRelative(-96f, 32f)
                arcTo(6f, 6f, 0f, false, false, 26f, 64f)
                verticalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(72.32f)
                lineToRelative(38.68f, 12.9f)
                arcTo(62f, 62f, 0f, false, false, 99f, 174.75f)
                curveToRelative(-19.25f, 6.53f, -36f, 19.59f, -48f, 38f)
                arcTo(6f, 6f, 0f, false, false, 61f, 219.28f)
                curveTo(76.47f, 195.59f, 100.88f, 182f, 128f, 182f)
                reflectiveCurveToRelative(51.53f, 13.59f, 67f, 37.28f)
                arcTo(6f, 6f, 0f, false, false, 205f, 212.72f)
                curveToRelative(-12f, -18.38f, -28.73f, -31.44f, -48f, -38f)
                arcToRelative(62f, 62f, 0f, false, false, 22.27f, -89.53f)
                lineTo(225.9f, 69.69f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -11.38f)
                close()
                moveTo(178f, 120f)
                arcTo(50f, 50f, 0f, true, true, 88.63f, 89.2f)
                lineToRelative(37.47f, 12.49f)
                arcToRelative(6f, 6f, 0f, false, false, 3.8f, 0f)
                lineTo(167.37f, 89.2f)
                arcTo(49.78f, 49.78f, 0f, false, true, 178f, 120f)
                close()
                moveTo(128f, 89.68f)
                lineTo(51f, 64f)
                lineToRelative(77f, -25.68f)
                lineTo(205f, 64f)
                close()
            }
        }.build()
        return _Student!!
    }

@Suppress("ObjectPropertyName")
private var _Student: ImageVector? = null
