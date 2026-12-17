package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Chair: ImageVector
    get() {
        if (_Chair != null) {
            return _Chair!!
        }
        _Chair = ImageVector.Builder(
            name = "Chair",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 256f)
                lineToRelative(0f, -181.8f)
                curveToRelative(-24.5f, 20.5f, -40f, 51.4f, -40f, 85.8f)
                lineToRelative(0f, 96f)
                lineToRelative(40f, 0f)
                close()
                moveToRelative(48f, 0f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, -205.4f)
                curveToRelative(-7.7f, -1.7f, -15.8f, -2.6f, -24f, -2.6f)
                reflectiveCurveToRelative(-16.3f, 0.9f, -24f, 2.6f)
                lineTo(200f, 256f)
                close()
                moveTo(296f, 74.2f)
                lineToRelative(0f, 181.8f)
                lineToRelative(40f, 0f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -34.4f, -15.5f, -65.2f, -40f, -85.8f)
                close()
                moveTo(32f, 256f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -96f)
                curveTo(64f, 71.6f, 135.6f, 0f, 224f, 0f)
                reflectiveCurveTo(384f, 71.6f, 384f, 160f)
                lineToRelative(0f, 96f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -96f)
                lineToRelative(-256f, 0f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -96f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
            }
        }.build()
        return _Chair!!
    }

@Suppress("ObjectPropertyName")
private var _Chair: ImageVector? = null
