package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Trademark: ImageVector
    get() {
        if (_Trademark != null) {
            return _Trademark!!
        }
        _Trademark = ImageVector.Builder(
            name = "Trademark",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(346.6f, 110.2f)
                curveToRelative(-7.8f, -11.7f, -22.4f, -17f, -35.9f, -12.9f)
                reflectiveCurveTo(288f, 113.9f, 288f, 128f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -150.3f)
                lineToRelative(69.4f, 104.1f)
                curveToRelative(5.9f, 8.9f, 15.9f, 14.2f, 26.6f, 14.2f)
                reflectiveCurveToRelative(20.7f, -5.3f, 26.6f, -14.2f)
                lineTo(544f, 233.7f)
                lineTo(544f, 384f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -14.1f, -9.2f, -26.5f, -22.7f, -30.6f)
                reflectiveCurveToRelative(-28.1f, 1.1f, -35.9f, 12.9f)
                lineTo(448f, 262.3f)
                lineTo(346.6f, 110.2f)
                close()
                moveTo(32f, 96f)
                curveTo(14.3f, 96f, 0f, 110.3f, 0f, 128f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -224f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineTo(32f, 96f)
                close()
            }
        }.build()
        return _Trademark!!
    }

@Suppress("ObjectPropertyName")
private var _Trademark: ImageVector? = null
