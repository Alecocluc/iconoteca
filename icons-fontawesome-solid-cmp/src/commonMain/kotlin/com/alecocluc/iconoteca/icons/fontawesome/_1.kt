package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid._1: ImageVector
    get() {
        if (__1 != null) {
            return __1!!
        }
        __1 = ImageVector.Builder(
            name = "_1",
            defaultWidth = 256.dp,
            defaultHeight = 512.dp,
            viewportWidth = 256f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 32f)
                curveTo(14.3f, 32f, 0f, 46.3f, 0f, 64f)
                reflectiveCurveTo(14.3f, 96f, 32f, 96f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, 320f)
                lineToRelative(-64f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(192f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -352f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineTo(32f, 32f)
                close()
            }
        }.build()
        return __1!!
    }

@Suppress("ObjectPropertyName")
private var __1: ImageVector? = null
