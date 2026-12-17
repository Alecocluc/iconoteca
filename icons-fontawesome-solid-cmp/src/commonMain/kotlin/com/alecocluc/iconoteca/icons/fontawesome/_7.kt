package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid._7: ImageVector
    get() {
        if (__7 != null) {
            return __7!!
        }
        __7 = ImageVector.Builder(
            name = "_7",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 64f)
                curveTo(0f, 46.3f, 14.3f, 32f, 32f, 32f)
                lineToRelative(256f, 0f)
                curveToRelative(11.5f, 0f, 22f, 6.1f, 27.7f, 16.1f)
                reflectiveCurveToRelative(5.7f, 22.2f, -0.1f, 32.1f)
                lineToRelative(-224f, 384f)
                curveToRelative(-8.9f, 15.3f, -28.5f, 20.4f, -43.8f, 11.5f)
                reflectiveCurveToRelative(-20.4f, -28.5f, -11.5f, -43.8f)
                lineTo(232.3f, 96f)
                lineTo(32f, 96f)
                curveTo(14.3f, 96f, 0f, 81.7f, 0f, 64f)
                close()
            }
        }.build()
        return __7!!
    }

@Suppress("ObjectPropertyName")
private var __7: ImageVector? = null
