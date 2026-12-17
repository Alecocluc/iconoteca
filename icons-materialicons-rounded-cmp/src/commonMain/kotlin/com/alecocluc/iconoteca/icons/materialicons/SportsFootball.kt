package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SportsFootball: ImageVector
    get() {
        if (_SportsFootball != null) {
            return _SportsFootball!!
        }
        _SportsFootball = ImageVector.Builder(
            name = "SportsFootball",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.02f, 15.62f)
                curveToRelative(-0.08f, 2.42f, 0.32f, 4.34f, 0.67f, 4.69f)
                reflectiveCurveToRelative(2.28f, 0.76f, 4.69f, 0.67f)
                lineToRelative(-5.36f, -5.36f)
                close()
                moveTo(13.08f, 3.28f)
                curveToRelative(-2.33f, 0.42f, -4.79f, 1.34f, -6.62f, 3.18f)
                reflectiveCurveToRelative(-2.76f, 4.29f, -3.18f, 6.62f)
                lineToRelative(7.63f, 7.63f)
                curveToRelative(2.34f, -0.41f, 4.79f, -1.34f, 6.62f, -3.18f)
                reflectiveCurveToRelative(2.76f, -4.29f, 3.18f, -6.62f)
                lineToRelative(-7.63f, -7.63f)
                close()
                moveToRelative(1.72f, 7.32f)
                lineToRelative(-4.2f, 4.2f)
                curveToRelative(-0.39f, 0.39f, -1.01f, 0.39f, -1.4f, 0f)
                reflectiveCurveToRelative(-0.39f, -1.01f, 0f, -1.4f)
                lineToRelative(4.2f, -4.2f)
                curveToRelative(0.39f, -0.39f, 1.01f, -0.39f, 1.4f, 0f)
                reflectiveCurveToRelative(0.39f, 1.01f, 0f, 1.4f)
                close()
                moveToRelative(6.18f, -2.22f)
                curveToRelative(0.08f, -2.42f, -0.32f, -4.34f, -0.67f, -4.69f)
                reflectiveCurveToRelative(-2.28f, -0.76f, -4.69f, -0.67f)
                lineToRelative(5.36f, 5.36f)
                close()
            }
        }.build()
        return _SportsFootball!!
    }

@Suppress("ObjectPropertyName")
private var _SportsFootball: ImageVector? = null
