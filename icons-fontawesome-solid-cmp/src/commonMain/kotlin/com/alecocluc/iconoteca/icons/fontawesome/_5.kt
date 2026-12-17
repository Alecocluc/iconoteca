package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid._5: ImageVector
    get() {
        if (__5 != null) {
            return __5!!
        }
        __5 = ImageVector.Builder(
            name = "_5",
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
                lineToRelative(224f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-192f, 0f)
                lineToRelative(0f, 112f)
                lineToRelative(120f, 0f)
                curveToRelative(75.1f, 0f, 136f, 60.9f, 136f, 136f)
                reflectiveCurveTo(259.1f, 480f, 184f, 480f)
                lineTo(32f, 480f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(152f, 0f)
                curveToRelative(39.8f, 0f, 72f, -32.2f, 72f, -72f)
                reflectiveCurveToRelative(-32.2f, -72f, -72f, -72f)
                lineTo(32f, 272f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineTo(0f, 64f)
                close()
            }
        }.build()
        return __5!!
    }

@Suppress("ObjectPropertyName")
private var __5: ImageVector? = null
