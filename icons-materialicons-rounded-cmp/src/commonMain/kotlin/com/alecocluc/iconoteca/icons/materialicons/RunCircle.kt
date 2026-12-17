package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.RunCircle: ImageVector
    get() {
        if (_RunCircle != null) {
            return _RunCircle!!
        }
        _RunCircle = ImageVector.Builder(
            name = "RunCircle",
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
                moveToRelative(1.5f, 4f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
                moveToRelative(1.91f, 5.91f)
                curveToRelative(-0.71f, -0.2f, -1.63f, -0.74f, -2.32f, -1.66f)
                lineToRelative(-0.41f, 2.35f)
                lineToRelative(1.19f, 1.3f)
                curveToRelative(0.08f, 0.08f, 0.13f, 0.2f, 0.13f, 0.32f)
                verticalLineToRelative(3.28f)
                curveToRelative(0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f)
                reflectiveCurveToRelative(-0.5f, -0.22f, -0.5f, -0.5f)
                verticalLineToRelative(-3.08f)
                lineToRelative(-1.11f, -1.21f)
                lineToRelative(-0.43f, 2.15f)
                curveToRelative(-0.05f, 0.27f, -0.32f, 0.45f, -0.59f, 0.39f)
                lineToRelative(-2.78f, -0.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.39f, -0.59f)
                curveToRelative(0.06f, -0.27f, 0.32f, -0.44f, 0.59f, -0.39f)
                lineToRelative(2.29f, 0.47f)
                lineToRelative(0.96f, -4.89f)
                lineToRelative(-1.54f, 0.57f)
                verticalLineToRelative(1.15f)
                curveToRelative(0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f)
                reflectiveCurveToRelative(-0.5f, -0.22f, -0.5f, -0.5f)
                verticalLineTo(10f)
                curveToRelative(0f, -0.21f, 0.13f, -0.4f, 0.33f, -0.47f)
                lineToRelative(2.95f, -1.09f)
                arcToRelative(1f, 1f, 0f, false, true, 1.25f, 0.51f)
                curveToRelative(0.65f, 1.35f, 1.55f, 1.85f, 2.1f, 2f)
                curveToRelative(0.22f, 0.05f, 0.37f, 0.23f, 0.37f, 0.45f)
                verticalLineToRelative(0.04f)
                curveToRelative(0f, 0.31f, -0.29f, 0.55f, -0.59f, 0.47f)
                close()
            }
        }.build()
        return _RunCircle!!
    }

@Suppress("ObjectPropertyName")
private var _RunCircle: ImageVector? = null
