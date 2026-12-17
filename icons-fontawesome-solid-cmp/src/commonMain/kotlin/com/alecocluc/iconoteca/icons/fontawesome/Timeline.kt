package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Timeline: ImageVector
    get() {
        if (_Timeline != null) {
            return _Timeline!!
        }
        _Timeline = ImageVector.Builder(
            name = "Timeline",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 169.3f)
                curveToRelative(28.3f, -12.3f, 48f, -40.5f, 48f, -73.3f)
                curveToRelative(0f, -44.2f, -35.8f, -80f, -80f, -80f)
                reflectiveCurveTo(48f, 51.8f, 48f, 96f)
                curveToRelative(0f, 32.8f, 19.7f, 61f, 48f, 73.3f)
                lineToRelative(0f, 54.7f)
                lineToRelative(-64f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(224f, 0f)
                lineToRelative(0f, 54.7f)
                curveToRelative(-28.3f, 12.3f, -48f, 40.5f, -48f, 73.3f)
                curveToRelative(0f, 44.2f, 35.8f, 80f, 80f, 80f)
                reflectiveCurveToRelative(80f, -35.8f, 80f, -80f)
                curveToRelative(0f, -32.8f, -19.7f, -61f, -48f, -73.3f)
                lineToRelative(0f, -54.7f)
                lineToRelative(224f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -54.7f)
                curveToRelative(28.3f, -12.3f, 48f, -40.5f, 48f, -73.3f)
                curveToRelative(0f, -44.2f, -35.8f, -80f, -80f, -80f)
                reflectiveCurveToRelative(-80f, 35.8f, -80f, 80f)
                curveToRelative(0f, 32.8f, 19.7f, 61f, 48f, 73.3f)
                lineToRelative(0f, 54.7f)
                lineToRelative(-256f, 0f)
                lineToRelative(0f, -54.7f)
                close()
            }
        }.build()
        return _Timeline!!
    }

@Suppress("ObjectPropertyName")
private var _Timeline: ImageVector? = null
