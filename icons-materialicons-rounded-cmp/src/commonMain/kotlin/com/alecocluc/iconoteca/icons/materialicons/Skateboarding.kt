package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Skateboarding: ImageVector
    get() {
        if (_Skateboarding != null) {
            return _Skateboarding!!
        }
        _Skateboarding = ImageVector.Builder(
            name = "Skateboarding",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                close()
                moveTo(7.25f, 22.5f)
                curveToRelative(-0.41f, 0f, -0.75f, 0.34f, -0.75f, 0.75f)
                reflectiveCurveToRelative(0.34f, 0.75f, 0.75f, 0.75f)
                reflectiveCurveToRelative(0.75f, -0.34f, 0.75f, -0.75f)
                reflectiveCurveToRelative(-0.34f, -0.75f, -0.75f, -0.75f)
                close()
                moveToRelative(8.5f, 0f)
                curveToRelative(-0.41f, 0f, -0.75f, 0.34f, -0.75f, 0.75f)
                reflectiveCurveToRelative(0.34f, 0.75f, 0.75f, 0.75f)
                reflectiveCurveToRelative(0.75f, -0.34f, 0.75f, -0.75f)
                reflectiveCurveToRelative(-0.34f, -0.75f, -0.75f, -0.75f)
                close()
                moveToRelative(3.49f, -3.5f)
                arcToRelative(0.72f, 0.72f, 0f, false, false, -0.59f, 0.3f)
                curveToRelative(-0.55f, 0.73f, -1.42f, 1.2f, -2.4f, 1.2f)
                horizontalLineTo(16f)
                verticalLineToRelative(-4.88f)
                curveToRelative(0f, -0.69f, -0.36f, -1.34f, -0.95f, -1.7f)
                lineToRelative(-3.37f, -2.08f)
                lineToRelative(1.8f, -2.89f)
                arcToRelative(6.507f, 6.507f, 0f, false, false, 4.39f, 2.96f)
                curveToRelative(0.6f, 0.11f, 1.13f, -0.39f, 1.13f, -0.99f)
                curveToRelative(0f, -0.48f, -0.35f, -0.89f, -0.83f, -0.98f)
                arcToRelative(4.503f, 4.503f, 0f, false, true, -3.3f, -2.64f)
                lineToRelative(-0.52f, -1.21f)
                curveTo(14.16f, 5.64f, 13.61f, 5f, 12.7f, 5f)
                horizontalLineTo(8.11f)
                curveToRelative(-0.69f, 0f, -1.33f, 0.36f, -1.7f, 0.94f)
                lineTo(5.03f, 8.15f)
                arcToRelative(1.003f, 1.003f, 0f, false, false, 1.7f, 1.06f)
                lineTo(8.1f, 7f)
                horizontalLineToRelative(2.35f)
                lineToRelative(-2.4f, 3.84f)
                curveToRelative(-0.31f, 0.5f, -0.39f, 1.11f, -0.21f, 1.67f)
                lineToRelative(1.34f, 4.15f)
                lineToRelative(-3.12f, 3.76f)
                curveToRelative(-0.7f, -0.16f, -1.3f, -0.57f, -1.71f, -1.12f)
                arcToRelative(0.749f, 0.749f, 0f, true, false, -1.2f, 0.9f)
                curveToRelative(0.82f, 1.1f, 2.13f, 1.8f, 3.6f, 1.8f)
                horizontalLineToRelative(9.5f)
                curveToRelative(1.47f, 0f, 2.78f, -0.7f, 3.6f, -1.8f)
                curveToRelative(0.1f, -0.14f, 0.15f, -0.3f, 0.15f, -0.45f)
                curveToRelative(0f, -0.39f, -0.32f, -0.75f, -0.76f, -0.75f)
                close()
                moveTo(14f, 20.5f)
                horizontalLineTo(8.6f)
                lineToRelative(2.21f, -2.67f)
                curveToRelative(0.43f, -0.52f, 0.57f, -1.21f, 0.37f, -1.86f)
                lineToRelative(-0.68f, -2.27f)
                lineToRelative(3.5f, 2.2f)
                verticalLineToRelative(4.6f)
                close()
            }
        }.build()
        return _Skateboarding!!
    }

@Suppress("ObjectPropertyName")
private var _Skateboarding: ImageVector? = null
