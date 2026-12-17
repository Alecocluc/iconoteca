package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Question: ImageVector
    get() {
        if (_Question != null) {
            return _Question!!
        }
        _Question = ImageVector.Builder(
            name = "Question",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 160f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                reflectiveCurveToRelative(96f, 43f, 96f, 96f)
                curveToRelative(0f, 42.7f, -27.9f, 78.9f, -66.5f, 91.4f)
                curveToRelative(-28.4f, 9.2f, -61.5f, 35.3f, -61.5f, 76.6f)
                lineToRelative(0f, 24f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -24f)
                curveToRelative(0f, -1.7f, 0.6f, -4.1f, 3.5f, -7.3f)
                curveToRelative(3f, -3.3f, 7.9f, -6.5f, 13.7f, -8.4f)
                curveToRelative(64.3f, -20.7f, 110.8f, -81f, 110.8f, -152.3f)
                curveToRelative(0f, -88.4f, -71.6f, -160f, -160f, -160f)
                reflectiveCurveTo(0f, 71.6f, 0f, 160f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                close()
                moveToRelative(96f, 352f)
                curveToRelative(22.1f, 0f, 40f, -17.9f, 40f, -40f)
                reflectiveCurveToRelative(-17.9f, -40f, -40f, -40f)
                reflectiveCurveToRelative(-40f, 17.9f, -40f, 40f)
                reflectiveCurveToRelative(17.9f, 40f, 40f, 40f)
                close()
            }
        }.build()
        return _Question!!
    }

@Suppress("ObjectPropertyName")
private var _Question: ImageVector? = null
