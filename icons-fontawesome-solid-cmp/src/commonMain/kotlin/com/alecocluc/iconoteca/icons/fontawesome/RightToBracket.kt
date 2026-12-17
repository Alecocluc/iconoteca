package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.RightToBracket: ImageVector
    get() {
        if (_RightToBracket != null) {
            return _RightToBracket!!
        }
        _RightToBracket = ImageVector.Builder(
            name = "RightToBracket",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(345f, 273f)
                curveToRelative(9.4f, -9.4f, 9.4f, -24.6f, 0f, -33.9f)
                lineTo(201f, 95f)
                curveToRelative(-6.9f, -6.9f, -17.2f, -8.9f, -26.2f, -5.2f)
                reflectiveCurveTo(160f, 102.3f, 160f, 112f)
                lineToRelative(0f, 80f)
                lineToRelative(-112f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(112f, 0f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 9.7f, 5.8f, 18.5f, 14.8f, 22.2f)
                reflectiveCurveToRelative(19.3f, 1.7f, 26.2f, -5.2f)
                lineTo(345f, 273f)
                close()
                moveToRelative(7f, 143f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(64f, 0f)
                curveToRelative(53f, 0f, 96f, -43f, 96f, -96f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                lineToRelative(-64f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-64f, 0f)
                close()
            }
        }.build()
        return _RightToBracket!!
    }

@Suppress("ObjectPropertyName")
private var _RightToBracket: ImageVector? = null
