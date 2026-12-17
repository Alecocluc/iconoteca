package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FlagCircle: ImageVector
    get() {
        if (_FlagCircle != null) {
            return _FlagCircle!!
        }
        _FlagCircle = ImageVector.Builder(
            name = "FlagCircle",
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
                moveToRelative(5f, 13f)
                horizontalLineToRelative(-3.38f)
                curveToRelative(-0.38f, 0f, -0.73f, -0.21f, -0.89f, -0.55f)
                lineTo(12f, 13f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(4.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                reflectiveCurveTo(8f, 17.66f, 8f, 17.25f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(4.38f)
                curveToRelative(0.38f, 0f, 0.73f, 0.21f, 0.89f, 0.55f)
                lineTo(15f, 9f)
                horizontalLineToRelative(2f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _FlagCircle!!
    }

@Suppress("ObjectPropertyName")
private var _FlagCircle: ImageVector? = null
