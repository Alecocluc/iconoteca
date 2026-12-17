package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.VolunteerActivism: ImageVector
    get() {
        if (_VolunteerActivism != null) {
            return _VolunteerActivism!!
        }
        _VolunteerActivism = ImageVector.Builder(
            name = "VolunteerActivism",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 11f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(7f, -5.7f)
                curveTo(10f, 3.45f, 11.45f, 2f, 13.3f, 2f)
                curveToRelative(1.04f, 0f, 2.05f, 0.49f, 2.7f, 1.25f)
                curveToRelative(0.65f, -0.76f, 1.66f, -1.25f, 2.7f, -1.25f)
                curveTo(20.55f, 2f, 22f, 3.45f, 22f, 5.3f)
                curveToRelative(0f, 2.1f, -2.5f, 4.51f, -5.33f, 7.09f)
                arcToRelative(1f, 1f, 0f, false, true, -1.35f, 0f)
                curveTo(12.5f, 9.81f, 10f, 7.4f, 10f, 5.3f)
                moveTo(19.99f, 17f)
                horizontalLineToRelative(-6.83f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, -0.33f, -0.06f)
                lineToRelative(-1.47f, -0.51f)
                arcToRelative(0.49f, 0.49f, 0f, false, true, -0.3f, -0.63f)
                curveToRelative(0.09f, -0.26f, 0.38f, -0.4f, 0.64f, -0.3f)
                lineToRelative(1.12f, 0.43f)
                curveToRelative(0.11f, 0.04f, 0.24f, 0.07f, 0.36f, 0.07f)
                horizontalLineToRelative(2.63f)
                curveToRelative(0.65f, 0f, 1.18f, -0.53f, 1.18f, -1.18f)
                curveToRelative(0f, -0.49f, -0.31f, -0.93f, -0.77f, -1.11f)
                lineTo(9.3f, 11.13f)
                curveToRelative(-0.22f, -0.09f, -0.46f, -0.13f, -0.7f, -0.13f)
                horizontalLineTo(7f)
                verticalLineToRelative(9.02f)
                lineToRelative(6.37f, 1.81f)
                curveToRelative(0.41f, 0.12f, 0.85f, 0.1f, 1.25f, -0.05f)
                lineTo(22f, 19f)
                curveToRelative(0f, -1.11f, -0.9f, -2f, -2.01f, -2f)
                close()
            }
        }.build()
        return _VolunteerActivism!!
    }

@Suppress("ObjectPropertyName")
private var _VolunteerActivism: ImageVector? = null
