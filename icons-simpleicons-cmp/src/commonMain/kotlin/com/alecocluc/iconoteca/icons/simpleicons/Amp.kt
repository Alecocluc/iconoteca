package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Amp: ImageVector
    get() {
        if (_Amp != null) {
            return _Amp!!
        }
        _Amp = ImageVector.Builder(
            name = "Amp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveToRelative(6.628f, 0f, 12f, 5.373f, 12f, 12f)
                reflectiveCurveToRelative(-5.372f, 12f, -12f, 12f)
                curveTo(5.373f, 24f, 0f, 18.627f, 0f, 12f)
                reflectiveCurveTo(5.373f, 0f, 12f, 0f)
                close()
                moveToRelative(-0.92f, 19.278f)
                lineToRelative(5.034f, -8.377f)
                arcToRelative(0.444f, 0.444f, 0f, false, false, 0.097f, -0.268f)
                arcToRelative(0.455f, 0.455f, 0f, false, false, -0.455f, -0.455f)
                lineToRelative(-2.851f, 0.004f)
                lineToRelative(0.924f, -5.468f)
                lineToRelative(-0.927f, -0.003f)
                lineToRelative(-5.018f, 8.367f)
                reflectiveCurveToRelative(-0.1f, 0.183f, -0.1f, 0.291f)
                curveToRelative(0f, 0.251f, 0.204f, 0.455f, 0.455f, 0.455f)
                lineToRelative(2.831f, -0.004f)
                lineToRelative(-0.901f, 5.458f)
                close()
            }
        }.build()
        return _Amp!!
    }

@Suppress("ObjectPropertyName")
private var _Amp: ImageVector? = null
