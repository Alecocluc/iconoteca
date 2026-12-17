package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PersonPregnant: ImageVector
    get() {
        if (_PersonPregnant != null) {
            return _PersonPregnant!!
        }
        _PersonPregnant = ImageVector.Builder(
            name = "PersonPregnant",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 80f)
                arcToRelative(56f, 56f, 0f, true, false, 0f, -112f)
                arcToRelative(56f, 56f, 0f, true, false, 0f, 112f)
                close()
                moveToRelative(80f, 321.2f)
                curveToRelative(8.6f, -4.5f, 16.8f, -10f, 24.3f, -16.5f)
                lineToRelative(4f, -3.4f)
                curveToRelative(22.6f, -19.4f, 35.7f, -47.7f, 35.7f, -77.6f)
                curveToRelative(0f, -35.9f, -18.8f, -69.1f, -49.6f, -87.6f)
                lineToRelative(-30.4f, -18.2f)
                lineToRelative(0f, -1.8f)
                curveToRelative(0f, -46.5f, -37.7f, -84.1f, -84.1f, -84.1f)
                curveToRelative(-28.1f, 0f, -54.4f, 14.1f, -70f, 37.5f)
                lineTo(21.4f, 270.2f)
                curveToRelative(-9.8f, 14.7f, -5.8f, 34.6f, 8.9f, 44.4f)
                reflectiveCurveToRelative(34.6f, 5.8f, 44.4f, -8.9f)
                lineToRelative(29f, -43.5f)
                lineToRelative(-30.5f, 113.5f)
                curveToRelative(-2.6f, 9.6f, -0.6f, 19.9f, 5.5f, 27.8f)
                reflectiveCurveTo(94f, 416f, 104f, 416f)
                lineToRelative(8f, 0f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -96f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -110.8f)
                close()
            }
        }.build()
        return _PersonPregnant!!
    }

@Suppress("ObjectPropertyName")
private var _PersonPregnant: ImageVector? = null
