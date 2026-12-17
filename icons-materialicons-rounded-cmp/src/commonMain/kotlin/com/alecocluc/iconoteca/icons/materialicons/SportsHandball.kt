package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SportsHandball: ImageVector
    get() {
        if (_SportsHandball != null) {
            return _SportsHandball!!
        }
        _SportsHandball = ImageVector.Builder(
            name = "SportsHandball",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.27f, 6f)
                curveToRelative(-0.55f, 0.95f, -0.22f, 2.18f, 0.73f, 2.73f)
                curveToRelative(0.95f, 0.55f, 2.18f, 0.22f, 2.73f, -0.73f)
                curveToRelative(0.55f, -0.95f, 0.22f, -2.18f, -0.73f, -2.73f)
                curveToRelative(-0.95f, -0.55f, -2.18f, -0.22f, -2.73f, 0.73f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.84f, 10.41f)
                lineToRelative(-2.6f, -1.5f)
                arcToRelative(5.024f, 5.024f, 0f, false, true, -2.18f, -6.07f)
                arcToRelative(0.991f, 0.991f, 0f, false, false, -0.43f, -1.21f)
                curveToRelative(-0.53f, -0.3f, -1.22f, -0.07f, -1.43f, 0.5f)
                curveToRelative(-0.95f, 2.51f, -0.35f, 5.35f, 1.46f, 7.27f)
                lineToRelative(-4.65f, 8.05f)
                curveToRelative(-0.28f, 0.48f, -0.11f, 1.09f, 0.37f, 1.37f)
                reflectiveCurveToRelative(1.09f, 0.11f, 1.37f, -0.37f)
                lineToRelative(1f, -1.73f)
                lineToRelative(1.73f, 1f)
                lineToRelative(-2.5f, 4.33f)
                curveToRelative(-0.28f, 0.48f, -0.11f, 1.09f, 0.37f, 1.37f)
                reflectiveCurveToRelative(1.09f, 0.11f, 1.37f, -0.37f)
                lineToRelative(5.79f, -10.02f)
                arcToRelative(5.03f, 5.03f, 0f, false, true, 0.66f, 4.72f)
                arcToRelative(0.999f, 0.999f, 0f, false, false, 1.87f, 0.7f)
                curveToRelative(0.97f, -2.62f, 0.41f, -5.84f, -2.2f, -8.04f)
                close()
                moveTo(12.75f, 3.8f)
                curveToRelative(0.72f, 0.41f, 1.63f, 0.17f, 2.05f, -0.55f)
                curveToRelative(0.41f, -0.72f, 0.17f, -1.63f, -0.55f, -2.05f)
                arcToRelative(1.501f, 1.501f, 0f, false, false, -1.5f, 2.6f)
                close()
            }
        }.build()
        return _SportsHandball!!
    }

@Suppress("ObjectPropertyName")
private var _SportsHandball: ImageVector? = null
