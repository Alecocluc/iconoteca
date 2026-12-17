package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Baby: ImageVector
    get() {
        if (_Baby != null) {
            return _Baby!!
        }
        _Baby = ImageVector.Builder(
            name = "Baby",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92f, 138f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 92f, 138f)
                close()
                moveToRelative(72f, -20f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 164f, 118f)
                close()
                moveToRelative(-11.2f, 44.92f)
                arcToRelative(47f, 47f, 0f, false, true, -49.6f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, -6.4f, 10.16f)
                arcToRelative(59f, 59f, 0f, false, false, 62.4f, 0f)
                arcToRelative(6f, 6f, 0f, true, false, -6.4f, -10.16f)
                close()
                moveTo(230f, 128f)
                arcTo(102f, 102f, 0f, true, true, 128f, 26f)
                arcTo(102.12f, 102.12f, 0f, false, true, 230f, 128f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(90.11f, 90.11f, 0f, false, false, -87.07f, -89.95f)
                curveTo(118.3f, 55.23f, 118f, 71.85f, 118f, 72f)
                arcToRelative(10f, 10f, 0f, false, false, 20f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                arcToRelative(22f, 22f, 0f, false, true, -44f, 0f)
                curveToRelative(0f, -0.75f, 0.15f, -15.82f, 10.14f, -33.22f)
                arcTo(90f, 90f, 0f, true, false, 218f, 128f)
                close()
            }
        }.build()
        return _Baby!!
    }

@Suppress("ObjectPropertyName")
private var _Baby: ImageVector? = null
