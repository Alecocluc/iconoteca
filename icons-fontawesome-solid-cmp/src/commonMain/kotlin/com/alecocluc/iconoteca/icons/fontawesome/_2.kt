package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid._2: ImageVector
    get() {
        if (__2 != null) {
            return __2!!
        }
        __2 = ImageVector.Builder(
            name = "_2",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(48f, 64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(171f, 0f)
                curveToRelative(60.2f, 0f, 109f, 48.8f, 109f, 109f)
                curveToRelative(0f, 43.8f, -26.2f, 83.3f, -66.4f, 100.4f)
                lineToRelative(-139.1f, 59f)
                curveTo(119f, 315.4f, 96f, 350.2f, 96f, 388.7f)
                lineToRelative(0f, 27.3f)
                lineToRelative(224f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(64f, 480f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -59.3f)
                curveToRelative(0f, -64.2f, 38.4f, -122.2f, 97.5f, -147.3f)
                lineToRelative(139.1f, -59f)
                curveToRelative(16.6f, -7.1f, 27.4f, -23.4f, 27.4f, -41.4f)
                curveToRelative(0f, -24.9f, -20.2f, -45f, -45f, -45f)
                lineTo(80f, 96f)
                curveTo(62.3f, 96f, 48f, 81.7f, 48f, 64f)
                close()
            }
        }.build()
        return __2!!
    }

@Suppress("ObjectPropertyName")
private var __2: ImageVector? = null
