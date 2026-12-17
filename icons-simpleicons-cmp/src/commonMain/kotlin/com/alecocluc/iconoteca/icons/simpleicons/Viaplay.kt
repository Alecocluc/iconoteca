package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Viaplay: ImageVector
    get() {
        if (_Viaplay != null) {
            return _Viaplay!!
        }
        _Viaplay = ImageVector.Builder(
            name = "Viaplay",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.2766f, 6.6383f)
                curveTo(0.4742f, 8.2432f, 0f, 10.0669f, 0f, 12f)
                reflectiveCurveToRelative(0.4742f, 3.7568f, 1.2766f, 5.3617f)
                lineTo(12f, 12f)
                close()
                moveTo(12f, 0f)
                curveTo(9.0456f, 0f, 6.3465f, 1.0578f, 4.231f, 2.845f)
                lineToRelative(12.5471f, 6.7477f)
                verticalLineToRelative(4.8146f)
                lineTo(4.231f, 21.155f)
                curveTo(6.31f, 22.9422f, 9.0456f, 24f, 12f, 24f)
                curveToRelative(6.6383f, 0f, 12f, -5.3617f, 12f, -12f)
                reflectiveCurveTo(18.6383f, 0f, 12f, 0f)
                close()
            }
        }.build()
        return _Viaplay!!
    }

@Suppress("ObjectPropertyName")
private var _Viaplay: ImageVector? = null
