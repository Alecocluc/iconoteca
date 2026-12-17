package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.DoNotDisturbOnTotalSilence: ImageVector
    get() {
        if (_DoNotDisturbOnTotalSilence != null) {
            return _DoNotDisturbOnTotalSilence!!
        }
        _DoNotDisturbOnTotalSilence = ImageVector.Builder(
            name = "DoNotDisturbOnTotalSilence",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(0f, 18f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                reflectiveCurveToRelative(3.59f, -8f, 8f, -8f)
                reflectiveCurveToRelative(8f, 3.59f, 8f, 8f)
                reflectiveCurveToRelative(-3.59f, 8f, -8f, 8f)
                close()
                moveToRelative(0f, -14f)
                curveToRelative(-3.3f, 0f, -6f, 2.7f, -6f, 6f)
                reflectiveCurveToRelative(2.7f, 6f, 6f, 6f)
                reflectiveCurveToRelative(6f, -2.7f, 6f, -6f)
                reflectiveCurveToRelative(-2.6f, -6f, -6f, -6f)
                close()
                moveToRelative(2f, 7f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _DoNotDisturbOnTotalSilence!!
    }

@Suppress("ObjectPropertyName")
private var _DoNotDisturbOnTotalSilence: ImageVector? = null
