package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ModeFanOff: ImageVector
    get() {
        if (_ModeFanOff != null) {
            return _ModeFanOff!!
        }
        _ModeFanOff = ImageVector.Builder(
            name = "ModeFanOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.34f, 8.36f)
                lineToRelative(-2.29f, 0.82f)
                curveToRelative(-0.18f, -0.13f, -0.38f, -0.25f, -0.58f, -0.34f)
                curveToRelative(0.17f, -0.83f, 0.63f, -1.58f, 1.36f, -2.06f)
                curveTo(16.85f, 5.44f, 16.18f, 2f, 13.39f, 2f)
                curveToRelative(-3.08f, 0f, -4.9f, 1.47f, -5.3f, 3.26f)
                lineTo(18.73f, 15.9f)
                curveToRelative(1.5f, 0.39f, 3.27f, -0.51f, 3.27f, -2.51f)
                curveToRelative(0f, -4.39f, -3.01f, -6.23f, -5.66f, -5.03f)
                close()
                moveTo(2.1f, 3.51f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineTo(5.27f, 8.1f)
                curveTo(3.77f, 7.7f, 2f, 8.61f, 2f, 10.61f)
                curveToRelative(0f, 4.4f, 3.01f, 6.24f, 5.66f, 5.03f)
                lineToRelative(2.29f, -0.82f)
                curveToRelative(0.18f, 0.13f, 0.38f, 0.25f, 0.58f, 0.34f)
                curveToRelative(-0.17f, 0.83f, -0.63f, 1.58f, -1.36f, 2.06f)
                curveTo(7.15f, 18.56f, 7.82f, 22f, 10.61f, 22f)
                curveToRelative(3.08f, 0f, 4.9f, -1.47f, 5.3f, -3.26f)
                lineToRelative(3.16f, 3.16f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(3.51f, 3.51f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                close()
            }
        }.build()
        return _ModeFanOff!!
    }

@Suppress("ObjectPropertyName")
private var _ModeFanOff: ImageVector? = null
