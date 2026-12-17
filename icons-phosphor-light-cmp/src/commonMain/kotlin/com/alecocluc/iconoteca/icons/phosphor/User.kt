package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.User: ImageVector
    get() {
        if (_User != null) {
            return _User!!
        }
        _User = ImageVector.Builder(
            name = "User",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.19f, 213f)
                curveToRelative(-15.81f, -27.32f, -40.63f, -46.49f, -69.47f, -54.62f)
                arcToRelative(70f, 70f, 0f, true, false, -63.44f, 0f)
                curveTo(67.44f, 166.5f, 42.62f, 185.67f, 26.81f, 213f)
                arcToRelative(6f, 6f, 0f, true, false, 10.38f, 6f)
                curveTo(56.4f, 185.81f, 90.34f, 166f, 128f, 166f)
                reflectiveCurveToRelative(71.6f, 19.81f, 90.81f, 53f)
                arcToRelative(6f, 6f, 0f, true, false, 10.38f, -6f)
                close()
                moveTo(70f, 96f)
                arcToRelative(58f, 58f, 0f, true, true, 58f, 58f)
                arcTo(58.07f, 58.07f, 0f, false, true, 70f, 96f)
                close()
            }
        }.build()
        return _User!!
    }

@Suppress("ObjectPropertyName")
private var _User: ImageVector? = null
