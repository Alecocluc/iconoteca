package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ChangeCircle: ImageVector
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
                moveToRelative(0f, 18f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                reflectiveCurveToRelative(3.59f, -8f, 8f, -8f)
                reflectiveCurveToRelative(8f, 3.59f, 8f, 8f)
                reflectiveCurveToRelative(-3.59f, 8f, -8f, 8f)
                close()
                moveToRelative(4.17f, -5.24f)
                lineToRelative(-1.1f, -1.1f)
                curveToRelative(0.71f, -1.33f, 0.53f, -3.01f, -0.59f, -4.13f)
                arcTo(3.482f, 3.482f, 0f, false, false, 12f, 8.5f)
                curveToRelative(-0.03f, 0f, -0.06f, 0.01f, -0.09f, 0.01f)
                lineTo(13f, 9.6f)
                lineToRelative(-1.06f, 1.06f)
                lineToRelative(-2.83f, -2.83f)
                lineTo(11.94f, 5f)
                lineTo(13f, 6.06f)
                lineToRelative(-0.96f, 0.96f)
                curveToRelative(1.27f, 0.01f, 2.53f, 0.48f, 3.5f, 1.44f)
                curveToRelative(1.7f, 1.71f, 1.91f, 4.36f, 0.63f, 6.3f)
                close()
                moveToRelative(-1.28f, 1.41f)
                lineTo(12.06f, 19f)
                lineTo(11f, 17.94f)
                lineToRelative(0.95f, -0.95f)
                arcToRelative(4.97f, 4.97f, 0f, false, true, -3.48f, -1.46f)
                arcToRelative(5.006f, 5.006f, 0f, false, true, -0.64f, -6.29f)
                lineToRelative(1.1f, 1.1f)
                curveToRelative(-0.71f, 1.33f, -0.53f, 3.01f, 0.59f, 4.13f)
                curveToRelative(0.7f, 0.7f, 1.63f, 1.04f, 2.56f, 1.01f)
                lineTo(11f, 14.4f)
                lineToRelative(1.06f, -1.06f)
                lineToRelative(2.83f, 2.83f)
                close()
            }
        }.build()
        return _ChangeCircle!!
    }

@Suppress("ObjectPropertyName")
private var _ChangeCircle: ImageVector? = null
