package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.VolunteerActivism: ImageVector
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
                moveTo(1f, 11f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(11f)
                horizontalLineTo(1f)
                close()
                moveToRelative(15f, -7.75f)
                curveTo(16.65f, 2.49f, 17.66f, 2f, 18.7f, 2f)
                curveTo(20.55f, 2f, 22f, 3.45f, 22f, 5.3f)
                curveToRelative(0f, 2.27f, -2.91f, 4.9f, -6f, 7.7f)
                curveToRelative(-3.09f, -2.81f, -6f, -5.44f, -6f, -7.7f)
                curveTo(10f, 3.45f, 11.45f, 2f, 13.3f, 2f)
                curveToRelative(1.04f, 0f, 2.05f, 0.49f, 2.7f, 1.25f)
                close()
                moveTo(20f, 17f)
                horizontalLineToRelative(-7f)
                lineToRelative(-2.09f, -0.73f)
                lineToRelative(0.33f, -0.94f)
                lineTo(13f, 16f)
                horizontalLineToRelative(2.82f)
                curveToRelative(0.65f, 0f, 1.18f, -0.53f, 1.18f, -1.18f)
                curveToRelative(0f, -0.49f, -0.31f, -0.93f, -0.77f, -1.11f)
                lineTo(8.97f, 11f)
                horizontalLineTo(7f)
                verticalLineToRelative(9.02f)
                lineTo(14f, 22f)
                lineToRelative(8.01f, -3f)
                curveToRelative(-0.01f, -1.1f, -0.9f, -2f, -2.01f, -2f)
                close()
            }
        }.build()
        return _VolunteerActivism!!
    }

@Suppress("ObjectPropertyName")
private var _VolunteerActivism: ImageVector? = null
