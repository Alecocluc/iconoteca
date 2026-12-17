package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.StaffAesculapius: ImageVector
    get() {
        if (_StaffAesculapius != null) {
            return _StaffAesculapius!!
        }
        _StaffAesculapius = ImageVector.Builder(
            name = "StaffAesculapius",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 32f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 32f)
                lineToRelative(64f, 0f)
                curveToRelative(53f, 0f, 96f, 43f, 96f, 96f)
                reflectiveCurveToRelative(-43f, 96f, -96f, 96f)
                lineToRelative(-16f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(16f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, 192f)
                lineToRelative(32f, 0f)
                curveToRelative(53f, 0f, 96f, 43f, 96f, 96f)
                curveToRelative(0f, 47.6f, -34.6f, 87.1f, -80f, 94.7f)
                lineToRelative(0f, -67f)
                curveToRelative(9.6f, -5.5f, 16f, -15.9f, 16f, -27.7f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(-32f, 0f)
                curveToRelative(-53f, 0f, -96f, -43f, -96f, -96f)
                curveToRelative(0f, -47.6f, 34.6f, -87.1f, 80f, -94.7f)
                lineToRelative(0f, 67f)
                curveToRelative(-9.6f, 5.5f, -16f, 15.9f, -16f, 27.7f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -192f)
                lineToRelative(-72.6f, 0f)
                curveToRelative(-11.1f, 19.1f, -31.7f, 32f, -55.4f, 32f)
                lineToRelative(-16f, 0f)
                curveTo(21.5f, 128f, 0f, 106.5f, 0f, 80f)
                reflectiveCurveTo(21.5f, 32f, 48f, 32f)
                lineToRelative(144f, 0f)
                close()
            }
        }.build()
        return _StaffAesculapius!!
    }

@Suppress("ObjectPropertyName")
private var _StaffAesculapius: ImageVector? = null
