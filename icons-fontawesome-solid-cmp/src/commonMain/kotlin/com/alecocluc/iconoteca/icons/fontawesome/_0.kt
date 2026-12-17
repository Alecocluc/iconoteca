package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid._0: ImageVector
    get() {
        if (__0 != null) {
            return __0!!
        }
        __0 = ImageVector.Builder(
            name = "_0",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 192f)
                curveTo(0f, 103.6f, 71.6f, 32f, 160f, 32f)
                reflectiveCurveToRelative(160f, 71.6f, 160f, 160f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 88.4f, -71.6f, 160f, -160f, 160f)
                reflectiveCurveTo(0f, 408.4f, 0f, 320f)
                lineTo(0f, 192f)
                close()
                moveTo(160f, 96f)
                curveToRelative(-53f, 0f, -96f, 43f, -96f, 96f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                reflectiveCurveToRelative(96f, -43f, 96f, -96f)
                lineToRelative(0f, -128f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                close()
            }
        }.build()
        return __0!!
    }

@Suppress("ObjectPropertyName")
private var __0: ImageVector? = null
