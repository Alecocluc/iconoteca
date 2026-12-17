package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HouseMedicalFlag: ImageVector
    get() {
        if (_HouseMedicalFlag != null) {
            return _HouseMedicalFlag!!
        }
        _HouseMedicalFlag = ImageVector.Builder(
            name = "HouseMedicalFlag",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(96f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, 288f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -448f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
                moveTo(267.5f, 59.1f)
                lineTo(400f, 186.9f)
                lineTo(400f, 503.4f)
                curveToRelative(-9.4f, 5.4f, -20.3f, 8.6f, -32f, 8.6f)
                lineToRelative(-256f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -144f)
                lineToRelative(-19.9f, 0f)
                curveTo(12.6f, 304f, 0f, 291.4f, 0f, 275.9f)
                curveTo(0f, 268.3f, 3.1f, 261f, 8.6f, 255.7f)
                lineTo(212.5f, 59.1f)
                curveTo(219.9f, 52f, 229.7f, 48f, 240f, 48f)
                reflectiveCurveToRelative(20.1f, 4f, 27.5f, 11.1f)
                close()
                moveTo(204.8f, 256.8f)
                lineToRelative(0f, 44f)
                lineToRelative(-44f, 0f)
                curveToRelative(-9.7f, 0f, -17.6f, 7.9f, -17.6f, 17.6f)
                lineToRelative(0f, 35.2f)
                curveToRelative(0f, 9.7f, 7.9f, 17.6f, 17.6f, 17.6f)
                lineToRelative(44f, 0f)
                lineToRelative(0f, 44f)
                curveToRelative(0f, 9.7f, 7.9f, 17.6f, 17.6f, 17.6f)
                lineToRelative(35.2f, 0f)
                curveToRelative(9.7f, 0f, 17.6f, -7.9f, 17.6f, -17.6f)
                lineToRelative(0f, -44f)
                lineToRelative(44f, 0f)
                curveToRelative(9.7f, 0f, 17.6f, -7.9f, 17.6f, -17.6f)
                lineToRelative(0f, -35.2f)
                curveToRelative(0f, -9.7f, -7.9f, -17.6f, -17.6f, -17.6f)
                lineToRelative(-44f, 0f)
                lineToRelative(0f, -44f)
                curveToRelative(0f, -9.7f, -7.9f, -17.6f, -17.6f, -17.6f)
                lineToRelative(-35.2f, 0f)
                curveToRelative(-9.7f, 0f, -17.6f, 7.9f, -17.6f, 17.6f)
                close()
            }
        }.build()
        return _HouseMedicalFlag!!
    }

@Suppress("ObjectPropertyName")
private var _HouseMedicalFlag: ImageVector? = null
