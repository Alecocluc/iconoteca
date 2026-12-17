package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.WindPower: ImageVector
    get() {
        if (_WindPower != null) {
            return _WindPower!!
        }
        _WindPower = ImageVector.Builder(
            name = "WindPower",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 3f)
                horizontalLineTo(5f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                close()
                moveTo(5f, 7f)
                horizontalLineTo(2f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(3f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                close()
                moveTo(4f, 21f)
                horizontalLineToRelative(3f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                close()
                moveToRelative(9.73f, -10.39f)
                curveToRelative(0.75f, 0.23f, 1.3f, 0.78f, 1.57f, 1.46f)
                lineToRelative(4.27f, -7.11f)
                arcToRelative(2.28f, 2.28f, 0f, false, false, -3.51f, -2.84f)
                lineToRelative(-3.43f, 3.21f)
                curveToRelative(-0.4f, 0.37f, -0.63f, 0.9f, -0.63f, 1.45f)
                verticalLineToRelative(3.93f)
                curveToRelative(0.36f, -0.15f, 0.98f, -0.33f, 1.73f, -0.1f)
                close()
                moveToRelative(-3.12f, 1.66f)
                curveToRelative(0.16f, -0.52f, 0.48f, -0.96f, 0.89f, -1.27f)
                horizontalLineTo(3.28f)
                arcToRelative(2.279f, 2.279f, 0f, false, false, -0.63f, 4.47f)
                lineToRelative(4.51f, 1.29f)
                curveToRelative(0.53f, 0.15f, 1.1f, 0.08f, 1.58f, -0.21f)
                lineToRelative(2.69f, -1.61f)
                arcToRelative(2.487f, 2.487f, 0f, false, true, -0.82f, -2.67f)
                close()
                moveToRelative(11.6f, 6.34f)
                lineToRelative(-2.28f, -4.1f)
                arcToRelative(2.05f, 2.05f, 0f, false, false, -1.26f, -0.97f)
                lineToRelative(-3.18f, -0.8f)
                curveToRelative(0.03f, 0.32f, 0f, 0.66f, -0.1f, 0.99f)
                arcTo(2.478f, 2.478f, 0f, false, true, 13f, 15.5f)
                curveToRelative(-0.61f, 0f, -0.99f, -0.22f, -1f, -0.22f)
                verticalLineTo(21f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                horizontalLineToRelative(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                verticalLineToRelative(-4.28f)
                lineToRelative(4.61f, 4.61f)
                curveToRelative(0.89f, 0.89f, 2.33f, 0.89f, 3.22f, 0f)
                curveToRelative(0.72f, -0.72f, 0.88f, -1.83f, 0.38f, -2.72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.56f, 14.43f)
                curveToRelative(0.79f, 0.24f, 1.63f, -0.2f, 1.87f, -1f)
                curveToRelative(0.24f, -0.79f, -0.2f, -1.63f, -1f, -1.87f)
                curveToRelative(-0.79f, -0.24f, -1.63f, 0.2f, -1.87f, 1f)
                curveToRelative(-0.24f, 0.79f, 0.21f, 1.63f, 1f, 1.87f)
                close()
            }
        }.build()
        return _WindPower!!
    }

@Suppress("ObjectPropertyName")
private var _WindPower: ImageVector? = null
