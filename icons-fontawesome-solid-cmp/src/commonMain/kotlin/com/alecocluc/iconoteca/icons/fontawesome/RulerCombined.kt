package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.RulerCombined: ImageVector
    get() {
        if (_RulerCombined != null) {
            return _RulerCombined!!
        }
        _RulerCombined = ImageVector.Builder(
            name = "RulerCombined",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 441.7f)
                curveTo(5.5f, 463.5f, 24.8f, 480f, 48f, 480f)
                lineToRelative(352f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, 72f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -72f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, 72f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -72f)
                lineToRelative(-72f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(72f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(-72f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(72f, 0f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineTo(48f, 32f)
                curveTo(21.5f, 32f, 0f, 53.5f, 0f, 80f)
                lineTo(0f, 432f)
                curveToRelative(0f, 3.3f, 0.3f, 6.6f, 1f, 9.7f)
                close()
            }
        }.build()
        return _RulerCombined!!
    }

@Suppress("ObjectPropertyName")
private var _RulerCombined: ImageVector? = null
