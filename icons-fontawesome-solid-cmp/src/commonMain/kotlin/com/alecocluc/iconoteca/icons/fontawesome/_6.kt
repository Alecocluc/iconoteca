package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid._6: ImageVector
    get() {
        if (__6 != null) {
            return __6!!
        }
        __6 = ImageVector.Builder(
            name = "_6",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 32f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-88f, 0f)
                curveToRelative(-48.6f, 0f, -88f, 39.4f, -88f, 88f)
                lineToRelative(0f, 32.2f)
                curveToRelative(22.9f, -15.3f, 50.4f, -24.2f, 80f, -24.2f)
                lineToRelative(48f, 0f)
                curveToRelative(79.5f, 0f, 144f, 64.5f, 144f, 144f)
                reflectiveCurveTo(287.5f, 480f, 208f, 480f)
                lineToRelative(-48f, 0f)
                curveTo(80.5f, 480f, 16f, 415.5f, 16f, 336f)
                lineToRelative(0f, -152f)
                curveTo(16f, 100.1f, 84.1f, 32f, 168f, 32f)
                lineToRelative(88f, 0f)
                close()
                moveTo(80f, 336f)
                curveToRelative(0f, 44.2f, 35.8f, 80f, 80f, 80f)
                lineToRelative(48f, 0f)
                curveToRelative(44.2f, 0f, 80f, -35.8f, 80f, -80f)
                reflectiveCurveToRelative(-35.8f, -80f, -80f, -80f)
                lineToRelative(-48f, 0f)
                curveToRelative(-44.2f, 0f, -80f, 35.8f, -80f, 80f)
                close()
            }
        }.build()
        return __6!!
    }

@Suppress("ObjectPropertyName")
private var __6: ImageVector? = null
