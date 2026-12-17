package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MarsAndVenusBurst: ImageVector
    get() {
        if (_MarsAndVenusBurst != null) {
            return _MarsAndVenusBurst!!
        }
        _MarsAndVenusBurst = ImageVector.Builder(
            name = "MarsAndVenusBurst",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(464f, -32f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(34.7f, 0f)
                lineToRelative(-63f, 63f)
                curveToRelative(-28.4f, -19.5f, -62.7f, -31f, -99.8f, -31f)
                curveToRelative(-97.2f, 0f, -176f, 78.8f, -176f, 176f)
                curveToRelative(0f, 86.3f, 62.1f, 158.1f, 144f, 173.1f)
                lineToRelative(0f, 34.9f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -32f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -34.9f)
                curveToRelative(81.9f, -15f, 144f, -86.8f, 144f, -173.1f)
                curveToRelative(0f, -37f, -11.4f, -71.4f, -31f, -99.8f)
                lineToRelative(63f, -63f)
                lineToRelative(0f, 34.7f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -112f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineTo(496f, -64f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                close()
                moveTo(368f, 96f)
                arcToRelative(112f, 112f, 0f, true, true, 0f, 224f)
                arcToRelative(112f, 112f, 0f, true, true, 0f, -224f)
                close()
                moveTo(190.9f, -21.9f)
                curveTo(188.4f, -28f, 182.6f, -32f, 176f, -32f)
                reflectiveCurveToRelative(-12.4f, 4f, -14.9f, 10.1f)
                lineToRelative(-29.4f, 74f)
                lineToRelative(-76.2f, -23.1f)
                curveToRelative(-6.3f, -1.9f, -13.1f, 0.2f, -17.2f, 5.3f)
                reflectiveCurveTo(33.8f, 46.5f, 37f, 52.2f)
                lineToRelative(39.5f, 69.1f)
                lineToRelative(-65.6f, 45.1f)
                curveToRelative(-5.4f, 3.7f, -8f, 10.3f, -6.5f, 16.7f)
                reflectiveCurveToRelative(6.7f, 11.2f, 13.1f, 12.2f)
                lineToRelative(78.7f, 12.2f)
                lineToRelative(-5.6f, 79.4f)
                curveToRelative(-0.5f, 6.5f, 3.1f, 12.7f, 9f, 15.5f)
                reflectiveCurveToRelative(12.9f, 1.8f, 17.8f, -2.6f)
                lineTo(152.1f, 268f)
                curveToRelative(-5.3f, -19.1f, -8.1f, -39.2f, -8.1f, -60f)
                curveToRelative(0f, -65.4f, 28f, -124.2f, 72.6f, -165.1f)
                lineTo(190.9f, -21.9f)
                close()
            }
        }.build()
        return _MarsAndVenusBurst!!
    }

@Suppress("ObjectPropertyName")
private var _MarsAndVenusBurst: ImageVector? = null
