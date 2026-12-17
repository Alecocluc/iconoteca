package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid._8: ImageVector
    get() {
        if (__8 != null) {
            return __8!!
        }
        __8 = ImageVector.Builder(
            name = "_8",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(304f, 160f)
                curveToRelative(0f, -70.7f, -57.3f, -128f, -128f, -128f)
                lineToRelative(-32f, 0f)
                curveToRelative(-70.7f, 0f, -128f, 57.3f, -128f, 128f)
                curveToRelative(0f, 34.6f, 13.7f, 66f, 36f, 89f)
                curveToRelative(-31.5f, 23.3f, -52f, 60.8f, -52f, 103f)
                curveToRelative(0f, 70.7f, 57.3f, 128f, 128f, 128f)
                lineToRelative(64f, 0f)
                curveToRelative(70.7f, 0f, 128f, -57.3f, 128f, -128f)
                curveToRelative(0f, -42.2f, -20.5f, -79.7f, -52f, -103f)
                curveToRelative(22.3f, -23f, 36f, -54.4f, 36f, -89f)
                close()
                moveTo(176.1f, 288f)
                lineToRelative(15.9f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                reflectiveCurveToRelative(-28.7f, 64f, -64f, 64f)
                lineToRelative(-64f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                reflectiveCurveToRelative(28.7f, -64f, 64f, -64f)
                lineToRelative(48.1f, 0f)
                close()
                moveToRelative(0f, -64f)
                lineTo(144f, 224f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(32f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                curveToRelative(0f, 35.3f, -28.6f, 64f, -64f, 64f)
                close()
            }
        }.build()
        return __8!!
    }

@Suppress("ObjectPropertyName")
private var __8: ImageVector? = null
