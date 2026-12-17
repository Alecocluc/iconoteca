package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.ChangeCircle: ImageVector
    get() {
        if (_ChangeCircle != null) {
            return _ChangeCircle!!
        }
        _ChangeCircle = ImageVector.Builder(
            name = "ChangeCircle",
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
                moveToRelative(0.06f, 17f)
                verticalLineToRelative(-2.01f)
                horizontalLineTo(12f)
                curveToRelative(-1.28f, 0f, -2.56f, -0.49f, -3.54f, -1.46f)
                arcToRelative(5.006f, 5.006f, 0f, false, true, -0.64f, -6.29f)
                lineToRelative(1.1f, 1.1f)
                curveToRelative(-0.71f, 1.33f, -0.53f, 3.01f, 0.59f, 4.13f)
                curveToRelative(0.7f, 0.7f, 1.62f, 1.03f, 2.54f, 1.01f)
                verticalLineToRelative(-2.14f)
                lineToRelative(2.83f, 2.83f)
                lineTo(12.06f, 19f)
                close()
                moveToRelative(4.11f, -4.24f)
                lineToRelative(-1.1f, -1.1f)
                curveToRelative(0.71f, -1.33f, 0.53f, -3.01f, -0.59f, -4.13f)
                arcTo(3.482f, 3.482f, 0f, false, false, 12f, 8.5f)
                horizontalLineToRelative(-0.06f)
                verticalLineToRelative(2.15f)
                lineTo(9.11f, 7.83f)
                lineTo(11.94f, 5f)
                verticalLineToRelative(2.02f)
                curveToRelative(1.3f, -0.02f, 2.61f, 0.45f, 3.6f, 1.45f)
                curveToRelative(1.7f, 1.7f, 1.91f, 4.35f, 0.63f, 6.29f)
                close()
            }
        }.build()
        return _ChangeCircle!!
    }

@Suppress("ObjectPropertyName")
private var _ChangeCircle: ImageVector? = null
