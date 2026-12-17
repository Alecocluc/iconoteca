package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Lightning: ImageVector
    get() {
        if (_Lightning != null) {
            return _Lightning!!
        }
        _Lightning = ImageVector.Builder(
            name = "Lightning",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.84f, 118.63f)
                arcToRelative(6f, 6f, 0f, false, false, -3.73f, -4.25f)
                lineTo(150.88f, 92.17f)
                lineToRelative(15f, -75f)
                arcToRelative(6f, 6f, 0f, false, false, -10.27f, -5.27f)
                lineToRelative(-112f, 120f)
                arcToRelative(6f, 6f, 0f, false, false, 2.28f, 9.71f)
                lineToRelative(59.23f, 22.21f)
                lineToRelative(-15f, 75f)
                arcToRelative(6f, 6f, 0f, false, false, 3.14f, 6.52f)
                arcTo(6.07f, 6.07f, 0f, false, false, 96f, 246f)
                arcToRelative(6f, 6f, 0f, false, false, 4.39f, -1.91f)
                lineToRelative(112f, -120f)
                arcTo(6f, 6f, 0f, false, false, 213.84f, 118.63f)
                close()
                moveTo(106f, 220.46f)
                lineToRelative(11.85f, -59.28f)
                arcToRelative(6f, 6f, 0f, false, false, -3.77f, -6.8f)
                lineToRelative(-55.6f, -20.85f)
                lineToRelative(91.46f, -98f)
                lineTo(138.12f, 94.82f)
                arcToRelative(6f, 6f, 0f, false, false, 3.77f, 6.8f)
                lineToRelative(55.6f, 20.85f)
                close()
            }
        }.build()
        return _Lightning!!
    }

@Suppress("ObjectPropertyName")
private var _Lightning: ImageVector? = null
