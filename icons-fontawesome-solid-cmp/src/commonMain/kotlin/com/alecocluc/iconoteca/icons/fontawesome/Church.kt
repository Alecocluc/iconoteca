package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Church: ImageVector
    get() {
        if (_Church != null) {
            return _Church!!
        }
        _Church = ImageVector.Builder(
            name = "Church",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, -8f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveTo(232f, -21.3f, 232f, -8f)
                lineToRelative(0f, 24f)
                lineToRelative(-32f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 48f)
                lineToRelative(-98.6f, 65.8f)
                curveTo(120f, 186.7f, 112f, 201.6f, 112f, 217.7f)
                lineToRelative(0f, 38.3f)
                lineToRelative(-79.8f, 45.6f)
                curveTo(12.3f, 313f, 0f, 334.2f, 0f, 357.1f)
                lineTo(0f, 448f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                curveToRelative(74.7f, 0f, 85.4f, 0f, 320f, 0f)
                lineToRelative(64f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -90.9f)
                curveToRelative(0f, -23f, -12.3f, -44.2f, -32.2f, -55.6f)
                lineTo(400f, 256f)
                lineTo(400f, 217.7f)
                curveToRelative(0f, -16f, -8f, -31f, -21.4f, -39.9f)
                lineToRelative(-98.6f, -65.8f)
                lineToRelative(0f, -48f)
                lineToRelative(32f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -24f)
                close()
                moveTo(256f, 320f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 80f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                close()
            }
        }.build()
        return _Church!!
    }

@Suppress("ObjectPropertyName")
private var _Church: ImageVector? = null
