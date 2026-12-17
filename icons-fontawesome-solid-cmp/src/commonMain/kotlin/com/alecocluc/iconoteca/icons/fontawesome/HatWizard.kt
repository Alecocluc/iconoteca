package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HatWizard: ImageVector
    get() {
        if (_HatWizard != null) {
            return _HatWizard!!
        }
        _HatWizard = ImageVector.Builder(
            name = "HatWizard",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 400f)
                lineToRelative(85.7f, -208.2f)
                curveToRelative(17f, -41.3f, 47.8f, -75.3f, 87.2f, -96.3f)
                lineTo(383.8f, 17.2f)
                curveToRelative(12.3f, -6.6f, 26.5f, 4.7f, 23f, 18.2f)
                lineTo(369.6f, 177.8f)
                curveToRelative(-1.1f, 4.1f, -1.6f, 8.3f, -1.6f, 12.6f)
                curveToRelative(0f, 6.3f, 1.2f, 12.6f, 3.6f, 18.5f)
                lineToRelative(76.4f, 191.1f)
                lineToRelative(-207.1f, 0f)
                lineToRelative(11.8f, -35.4f)
                lineToRelative(40.4f, -13.5f)
                curveToRelative(6.5f, -2.2f, 10.9f, -8.3f, 10.9f, -15.2f)
                reflectiveCurveToRelative(-4.4f, -13f, -10.9f, -15.2f)
                lineToRelative(-40.4f, -13.5f)
                lineToRelative(-13.5f, -40.4f)
                curveTo(237f, 260.4f, 230.9f, 256f, 224f, 256f)
                reflectiveCurveToRelative(-13f, 4.4f, -15.2f, 10.9f)
                lineToRelative(-13.5f, 40.4f)
                lineToRelative(-40.4f, 13.5f)
                curveTo(148.4f, 323f, 144f, 329.1f, 144f, 336f)
                reflectiveCurveToRelative(4.4f, 13f, 10.9f, 15.2f)
                lineToRelative(40.4f, 13.5f)
                lineToRelative(11.8f, 35.4f)
                lineToRelative(-143.1f, 0f)
                close()
                moveTo(279.6f, 141.5f)
                curveToRelative(-1.1f, -3.3f, -4.1f, -5.5f, -7.6f, -5.5f)
                reflectiveCurveToRelative(-6.5f, 2.2f, -7.6f, 5.5f)
                lineToRelative(-6.7f, 20.2f)
                lineToRelative(-20.2f, 6.7f)
                curveToRelative(-3.3f, 1.1f, -5.5f, 4.1f, -5.5f, 7.6f)
                reflectiveCurveToRelative(2.2f, 6.5f, 5.5f, 7.6f)
                lineToRelative(20.2f, 6.7f)
                lineToRelative(6.7f, 20.2f)
                curveToRelative(1.1f, 3.3f, 4.1f, 5.5f, 7.6f, 5.5f)
                reflectiveCurveToRelative(6.5f, -2.2f, 7.6f, -5.5f)
                lineToRelative(6.7f, -20.2f)
                lineToRelative(20.2f, -6.7f)
                curveToRelative(3.3f, -1.1f, 5.5f, -4.1f, 5.5f, -7.6f)
                reflectiveCurveToRelative(-2.2f, -6.5f, -5.5f, -7.6f)
                lineToRelative(-20.2f, -6.7f)
                lineToRelative(-6.7f, -20.2f)
                close()
                moveTo(32f, 448f)
                lineToRelative(448f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(32f, 512f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                close()
            }
        }.build()
        return _HatWizard!!
    }

@Suppress("ObjectPropertyName")
private var _HatWizard: ImageVector? = null
