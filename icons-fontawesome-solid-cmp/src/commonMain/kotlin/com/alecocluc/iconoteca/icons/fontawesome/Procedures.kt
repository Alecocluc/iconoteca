package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Procedures: ImageVector
    get() {
        if (_Procedures != null) {
            return _Procedures!!
        }
        _Procedures = ImageVector.Builder(
            name = "Procedures",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(531.2f, -22.4f)
                lineTo(572f, 32f)
                lineTo(616f, 32f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-56f, 0f)
                curveToRelative(-7.6f, 0f, -14.7f, -3.6f, -19.2f, -9.6f)
                lineToRelative(-24.1f, -32.1f)
                lineToRelative(-47f, 99.9f)
                curveToRelative(-3.7f, 7.8f, -11.3f, 13.1f, -19.9f, 13.7f)
                reflectiveCurveToRelative(-16.9f, -3.4f, -21.7f, -10.6f)
                lineTo(387.2f, 80f)
                lineTo(344f, 80f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(56f, 0f)
                curveToRelative(8f, 0f, 15.5f, 4f, 20f, 10.7f)
                lineToRelative(24.4f, 36.6f)
                lineToRelative(45.9f, -97.5f)
                curveToRelative(3.6f, -7.6f, 10.9f, -12.8f, 19.3f, -13.7f)
                reflectiveCurveToRelative(16.6f, 2.7f, 21.6f, 9.5f)
                close()
                moveTo(320f, 160f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(9.5f, 0f)
                lineToRelative(26.6f, 39.9f)
                curveToRelative(14.4f, 21.6f, 39.3f, 33.8f, 65.2f, 31.9f)
                reflectiveCurveToRelative(48.8f, -17.6f, 59.8f, -41.1f)
                lineTo(527f, 129.2f)
                curveToRelative(45.9f, 7.2f, 81f, 46.9f, 81f, 94.8f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                lineToRelative(-448f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineTo(32f, 64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveTo(96f, 46.3f, 96f, 64f)
                lineToRelative(0f, 224f)
                lineToRelative(224f, 0f)
                lineToRelative(0f, -128f)
                close()
                moveTo(144f, 192f)
                arcToRelative(64f, 64f, 0f, true, true, 128f, 0f)
                arcToRelative(64f, 64f, 0f, true, true, -128f, 0f)
                close()
            }
        }.build()
        return _Procedures!!
    }

@Suppress("ObjectPropertyName")
private var _Procedures: ImageVector? = null
