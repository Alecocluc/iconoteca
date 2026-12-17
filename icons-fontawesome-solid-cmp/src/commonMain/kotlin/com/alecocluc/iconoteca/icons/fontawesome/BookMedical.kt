package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BookMedical: ImageVector
    get() {
        if (_BookMedical != null) {
            return _BookMedical!!
        }
        _BookMedical = ImageVector.Builder(
            name = "BookMedical",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 512f)
                lineToRelative(320f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(0f, -66.7f)
                curveToRelative(18.6f, -6.6f, 32f, -24.4f, 32f, -45.3f)
                lineToRelative(0f, -288f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineTo(96f, 0f)
                curveTo(43f, 0f, 0f, 43f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                close()
                moveTo(64f, 416f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(256f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-256f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                close()
                moveTo(192f, 120f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(32f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 40f)
                lineToRelative(40f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineToRelative(-40f, 0f)
                lineToRelative(0f, 40f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineToRelative(-32f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -40f)
                lineToRelative(-40f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(40f, 0f)
                lineToRelative(0f, -40f)
                close()
            }
        }.build()
        return _BookMedical!!
    }

@Suppress("ObjectPropertyName")
private var _BookMedical: ImageVector? = null
