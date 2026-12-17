package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HandLizard: ImageVector
    get() {
        if (_HandLizard != null) {
            return _HandLizard!!
        }
        _HandLizard = ImageVector.Builder(
            name = "HandLizard",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 112f)
                curveTo(0f, 85.5f, 21.5f, 64f, 48f, 64f)
                lineToRelative(238.5f, 0f)
                curveToRelative(36.8f, 0f, 71.2f, 18f, 92.1f, 48.2f)
                lineToRelative(113.5f, 164f)
                curveToRelative(13f, 18.7f, 19.9f, 41f, 19.9f, 63.8f)
                lineToRelative(0f, 76f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-96f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -13.8f)
                lineToRelative(-78.1f, -50.2f)
                lineToRelative(-161.9f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                reflectiveCurveToRelative(21.5f, -48f, 48f, -48f)
                lineToRelative(128f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                reflectiveCurveToRelative(-21.5f, -48f, -48f, -48f)
                lineTo(48f, 160f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                close()
            }
        }.build()
        return _HandLizard!!
    }

@Suppress("ObjectPropertyName")
private var _HandLizard: ImageVector? = null
