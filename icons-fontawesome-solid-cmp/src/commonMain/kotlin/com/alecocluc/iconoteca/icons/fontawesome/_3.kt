package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid._3: ImageVector
    get() {
        if (__3 != null) {
            return __3!!
        }
        __3 = ImageVector.Builder(
            name = "_3",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 288f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(112f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                reflectiveCurveToRelative(-28.7f, -64f, -64f, -64f)
                lineTo(32f, 96f)
                curveTo(14.3f, 96f, 0f, 81.7f, 0f, 64f)
                reflectiveCurveTo(14.3f, 32f, 32f, 32f)
                lineToRelative(160f, 0f)
                curveToRelative(70.7f, 0f, 128f, 57.3f, 128f, 128f)
                curveToRelative(0f, 38.2f, -16.8f, 72.5f, -43.3f, 96f)
                curveToRelative(26.6f, 23.5f, 43.3f, 57.8f, 43.3f, 96f)
                curveToRelative(0f, 70.7f, -57.3f, 128f, -128f, 128f)
                lineTo(32f, 480f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(160f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                reflectiveCurveToRelative(-28.7f, -64f, -64f, -64f)
                lineTo(80f, 288f)
                close()
            }
        }.build()
        return __3!!
    }

@Suppress("ObjectPropertyName")
private var __3: ImageVector? = null
