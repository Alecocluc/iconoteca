package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid._9: ImageVector
    get() {
        if (__9 != null) {
            return __9!!
        }
        __9 = ImageVector.Builder(
            name = "_9",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 320f)
                curveToRelative(29.6f, 0f, 57.1f, -8.9f, 80f, -24.2f)
                lineToRelative(0f, 32.2f)
                curveToRelative(0f, 48.6f, -39.4f, 88f, -88f, 88f)
                lineTo(96f, 416f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(104f, 0f)
                curveToRelative(83.9f, 0f, 152f, -68.1f, 152f, -152f)
                lineToRelative(0f, -152.1f)
                curveTo(351.9f, 96.4f, 287.5f, 32f, 208f, 32f)
                lineToRelative(-48f, 0f)
                curveTo(80.5f, 32f, 16f, 96.5f, 16f, 176f)
                reflectiveCurveTo(80.5f, 320f, 160f, 320f)
                lineToRelative(48f, 0f)
                close()
                moveToRelative(80f, -144f)
                curveToRelative(0f, 44.2f, -35.8f, 80f, -80f, 80f)
                lineToRelative(-48f, 0f)
                curveToRelative(-44.2f, 0f, -80f, -35.8f, -80f, -80f)
                reflectiveCurveToRelative(35.8f, -80f, 80f, -80f)
                lineToRelative(48f, 0f)
                curveToRelative(44.2f, 0f, 80f, 35.8f, 80f, 80f)
                close()
            }
        }.build()
        return __9!!
    }

@Suppress("ObjectPropertyName")
private var __9: ImageVector? = null
