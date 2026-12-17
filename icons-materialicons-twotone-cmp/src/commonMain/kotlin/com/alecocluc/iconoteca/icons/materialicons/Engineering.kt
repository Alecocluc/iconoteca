package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Engineering: ImageVector
    get() {
        if (_Engineering != null) {
            return _Engineering!!
        }
        _Engineering = ImageVector.Builder(
            name = "Engineering",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(9f, 11f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                horizontalLineTo(7f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                close()
                moveTo(7.5f, 6f)
                curveToRelative(0.28f, 0f, 0.5f, -0.22f, 0.5f, -0.5f)
                verticalLineTo(4.14f)
                curveToRelative(-0.36f, 0.09f, -0.69f, 0.23f, -1f, 0.41f)
                verticalLineToRelative(0.95f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
                moveToRelative(3f, 0f)
                curveToRelative(0.28f, 0f, 0.5f, -0.22f, 0.5f, -0.5f)
                verticalLineToRelative(-0.95f)
                curveToRelative(-0.31f, -0.18f, -0.64f, -0.32f, -1f, -0.41f)
                verticalLineTo(5.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
                moveTo(9f, 17f)
                curveToRelative(-2.69f, 0f, -5.77f, 1.28f, -6f, 2f)
                horizontalLineToRelative(12f)
                curveToRelative(-0.2f, -0.71f, -3.3f, -2f, -6f, -2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 15f)
                curveToRelative(-2.67f, 0f, -8f, 1.34f, -8f, 4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -2.66f, -5.33f, -4f, -8f, -4f)
                close()
                moveToRelative(-6f, 4f)
                curveToRelative(0.22f, -0.72f, 3.31f, -2f, 6f, -2f)
                curveToRelative(2.7f, 0f, 5.8f, 1.29f, 6f, 2f)
                horizontalLineTo(3f)
                close()
                moveTo(4.74f, 9f)
                horizontalLineTo(5f)
                curveToRelative(0f, 2.21f, 1.79f, 4f, 4f, 4f)
                reflectiveCurveToRelative(4f, -1.79f, 4f, -4f)
                horizontalLineToRelative(0.26f)
                curveToRelative(0.27f, 0f, 0.49f, -0.22f, 0.49f, -0.49f)
                verticalLineToRelative(-0.02f)
                arcToRelative(0.49f, 0.49f, 0f, false, false, -0.49f, -0.49f)
                horizontalLineTo(13f)
                curveToRelative(0f, -1.48f, -0.81f, -2.75f, -2f, -3.45f)
                verticalLineToRelative(0.95f)
                curveToRelative(0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f)
                reflectiveCurveToRelative(-0.5f, -0.22f, -0.5f, -0.5f)
                verticalLineTo(4.14f)
                curveTo(9.68f, 4.06f, 9.35f, 4f, 9f, 4f)
                reflectiveCurveToRelative(-0.68f, 0.06f, -1f, 0.14f)
                verticalLineTo(5.5f)
                curveToRelative(0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f)
                reflectiveCurveTo(7f, 5.78f, 7f, 5.5f)
                verticalLineToRelative(-0.95f)
                curveTo(5.81f, 5.25f, 5f, 6.52f, 5f, 8f)
                horizontalLineToRelative(-0.26f)
                arcToRelative(0.49f, 0.49f, 0f, false, false, -0.49f, 0.49f)
                verticalLineToRelative(0.03f)
                curveToRelative(0f, 0.26f, 0.22f, 0.48f, 0.49f, 0.48f)
                close()
                moveTo(11f, 9f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(10.98f, -2.77f)
                lineToRelative(0.93f, -0.83f)
                lineToRelative(-0.75f, -1.3f)
                lineToRelative(-1.19f, 0.39f)
                curveToRelative(-0.14f, -0.11f, -0.3f, -0.2f, -0.47f, -0.27f)
                lineTo(20.25f, 3f)
                horizontalLineToRelative(-1.5f)
                lineToRelative(-0.25f, 1.22f)
                curveToRelative(-0.17f, 0.07f, -0.33f, 0.16f, -0.48f, 0.27f)
                lineToRelative(-1.18f, -0.39f)
                lineToRelative(-0.75f, 1.3f)
                lineToRelative(0.93f, 0.83f)
                curveToRelative(-0.02f, 0.17f, -0.02f, 0.35f, 0f, 0.52f)
                lineToRelative(-0.93f, 0.85f)
                lineToRelative(0.75f, 1.3f)
                lineToRelative(1.2f, -0.38f)
                curveToRelative(0.13f, 0.1f, 0.28f, 0.18f, 0.43f, 0.25f)
                lineToRelative(0.28f, 1.23f)
                horizontalLineToRelative(1.5f)
                lineToRelative(0.27f, -1.22f)
                curveToRelative(0.16f, -0.07f, 0.3f, -0.15f, 0.44f, -0.25f)
                lineToRelative(1.19f, 0.38f)
                lineToRelative(0.75f, -1.3f)
                lineToRelative(-0.93f, -0.85f)
                curveToRelative(0.03f, -0.19f, 0.02f, -0.36f, 0.01f, -0.53f)
                close()
                moveTo(19.5f, 7.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                close()
                moveToRelative(-0.23f, 4.56f)
                lineToRelative(0.66f, -0.59f)
                lineToRelative(-0.54f, -0.93f)
                lineToRelative(-0.85f, 0.28f)
                curveToRelative(-0.1f, -0.08f, -0.21f, -0.14f, -0.33f, -0.19f)
                lineToRelative(-0.17f, -0.88f)
                horizontalLineToRelative(-1.07f)
                lineToRelative(-0.18f, 0.87f)
                curveToRelative(-0.12f, 0.05f, -0.24f, 0.12f, -0.34f, 0.19f)
                lineToRelative(-0.84f, -0.28f)
                lineToRelative(-0.54f, 0.93f)
                lineToRelative(0.66f, 0.59f)
                curveToRelative(-0.01f, 0.13f, -0.01f, 0.25f, 0f, 0.37f)
                lineToRelative(-0.66f, 0.61f)
                lineToRelative(0.54f, 0.93f)
                lineToRelative(0.86f, -0.27f)
                curveToRelative(0.1f, 0.07f, 0.2f, 0.13f, 0.31f, 0.18f)
                lineToRelative(0.18f, 0.88f)
                horizontalLineToRelative(1.07f)
                lineToRelative(0.19f, -0.87f)
                curveToRelative(0.11f, -0.05f, 0.22f, -0.11f, 0.32f, -0.18f)
                lineToRelative(0.85f, 0.27f)
                lineToRelative(0.54f, -0.93f)
                lineToRelative(-0.66f, -0.61f)
                curveToRelative(0.01f, -0.13f, 0.01f, -0.25f, 0f, -0.37f)
                close()
                moveToRelative(-1.77f, 1.08f)
                curveToRelative(-0.49f, 0f, -0.89f, -0.4f, -0.89f, -0.89f)
                reflectiveCurveToRelative(0.4f, -0.89f, 0.89f, -0.89f)
                reflectiveCurveToRelative(0.89f, 0.4f, 0.89f, 0.89f)
                reflectiveCurveToRelative(-0.4f, 0.89f, -0.89f, 0.89f)
                close()
            }
        }.build()
        return _Engineering!!
    }

@Suppress("ObjectPropertyName")
private var _Engineering: ImageVector? = null
