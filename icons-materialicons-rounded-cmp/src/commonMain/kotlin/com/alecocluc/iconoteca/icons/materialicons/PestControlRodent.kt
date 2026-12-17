package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PestControlRodent: ImageVector
    get() {
        if (_PestControlRodent != null) {
            return _PestControlRodent!!
        }
        _PestControlRodent = ImageVector.Builder(
            name = "PestControlRodent",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.31f, 17.38f)
                lineToRelative(-2.39f, -2.13f)
                curveToRelative(0.52f, -2.36f, -1.36f, -4.25f, -3.42f, -4.25f)
                curveToRelative(-1.16f, 0f, -3.5f, 0.9f, -3.5f, 3.5f)
                curveToRelative(0f, 0.81f, 0.27f, 1.55f, 0.74f, 2.15f)
                curveToRelative(0.15f, 0.2f, 0.14f, 0.48f, -0.04f, 0.66f)
                arcToRelative(0.51f, 0.51f, 0f, false, true, -0.75f, -0.04f)
                curveToRelative(-0.6f, -0.77f, -0.95f, -1.73f, -0.95f, -2.77f)
                curveToRelative(0f, -1.7f, 0.96f, -3.17f, 2.35f, -3.93f)
                arcToRelative(5f, 5f, 0f, false, false, -2.28f, -0.57f)
                curveToRelative(-2.38f, 0f, -4.37f, 1.65f, -4.91f, 3.87f)
                arcToRelative(2.993f, 2.993f, 0f, false, true, -2.15f, -3.14f)
                curveTo(4.15f, 9.16f, 5.54f, 8f, 7.11f, 8f)
                horizontalLineToRelative(2f)
                curveToRelative(1.58f, 0f, 2.75f, -0.95f, 2.87f, -2.25f)
                arcTo(2.49f, 2.49f, 0f, false, false, 9.5f, 3f)
                horizontalLineTo(8.05f)
                curveToRelative(-0.5f, 0f, -0.96f, 0.34f, -1.04f, 0.83f)
                curveTo(6.91f, 4.46f, 7.39f, 5f, 8f, 5f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                reflectiveCurveToRelative(-0.22f, 0.5f, -0.5f, 0.5f)
                horizontalLineTo(7.16f)
                curveToRelative(-2.67f, 0f, -4.99f, 2.03f, -5.15f, 4.7f)
                arcTo(4.995f, 4.995f, 0f, false, false, 6f, 15.9f)
                verticalLineToRelative(0.03f)
                curveTo(6f, 18.73f, 8.27f, 21f, 11.07f, 21f)
                horizontalLineToRelative(8.86f)
                curveToRelative(1.87f, 0f, 2.81f, -2.34f, 1.38f, -3.62f)
                close()
                moveTo(18f, 19f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _PestControlRodent!!
    }

@Suppress("ObjectPropertyName")
private var _PestControlRodent: ImageVector? = null
