package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Forward30: ImageVector
    get() {
        if (_Forward30 != null) {
            return _Forward30!!
        }
        _Forward30 = ImageVector.Builder(
            name = "Forward30",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 13f)
                curveToRelative(0f, 3.31f, -2.69f, 6f, -6f, 6f)
                reflectiveCurveToRelative(-6f, -2.69f, -6f, -6f)
                reflectiveCurveToRelative(2.69f, -6f, 6f, -6f)
                verticalLineToRelative(4f)
                lineToRelative(5f, -5f)
                lineToRelative(-5f, -5f)
                verticalLineToRelative(4f)
                curveToRelative(-4.42f, 0f, -8f, 3.58f, -8f, 8f)
                reflectiveCurveToRelative(3.58f, 8f, 8f, 8f)
                reflectiveCurveToRelative(8f, -3.58f, 8f, -8f)
                horizontalLineToRelative(-2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.06f, 15.38f)
                curveToRelative(-0.29f, 0f, -0.62f, -0.17f, -0.62f, -0.54f)
                horizontalLineToRelative(-0.85f)
                curveToRelative(0f, 0.97f, 0.9f, 1.23f, 1.45f, 1.23f)
                curveToRelative(0.87f, 0f, 1.51f, -0.46f, 1.51f, -1.25f)
                curveToRelative(0f, -0.66f, -0.45f, -0.9f, -0.71f, -1f)
                curveToRelative(0.11f, -0.05f, 0.65f, -0.32f, 0.65f, -0.92f)
                curveToRelative(0f, -0.21f, -0.05f, -1.22f, -1.44f, -1.22f)
                curveToRelative(-0.62f, 0f, -1.4f, 0.35f, -1.4f, 1.16f)
                horizontalLineToRelative(0.85f)
                curveToRelative(0f, -0.34f, 0.31f, -0.48f, 0.57f, -0.48f)
                curveToRelative(0.59f, 0f, 0.58f, 0.5f, 0.58f, 0.54f)
                curveToRelative(0f, 0.52f, -0.41f, 0.59f, -0.63f, 0.59f)
                horizontalLineToRelative(-0.46f)
                verticalLineToRelative(0.66f)
                horizontalLineToRelative(0.45f)
                curveToRelative(0.65f, 0f, 0.7f, 0.42f, 0.7f, 0.64f)
                curveToRelative(0f, 0.32f, -0.21f, 0.59f, -0.65f, 0.59f)
                close()
                moveToRelative(3.79f, -3.7f)
                curveToRelative(-0.14f, 0f, -1.44f, -0.08f, -1.44f, 1.82f)
                verticalLineToRelative(0.74f)
                curveToRelative(0f, 1.9f, 1.31f, 1.82f, 1.44f, 1.82f)
                curveToRelative(0.14f, 0f, 1.44f, 0.09f, 1.44f, -1.82f)
                verticalLineToRelative(-0.74f)
                curveToRelative(0.01f, -1.91f, -1.3f, -1.82f, -1.44f, -1.82f)
                close()
                moveToRelative(0.6f, 2.67f)
                curveToRelative(0f, 0.77f, -0.21f, 1.03f, -0.59f, 1.03f)
                reflectiveCurveToRelative(-0.6f, -0.26f, -0.6f, -1.03f)
                verticalLineToRelative(-0.97f)
                curveToRelative(0f, -0.75f, 0.22f, -1.01f, 0.59f, -1.01f)
                curveToRelative(0.38f, 0f, 0.6f, 0.26f, 0.6f, 1.01f)
                verticalLineToRelative(0.97f)
                close()
            }
        }.build()
        return _Forward30!!
    }

@Suppress("ObjectPropertyName")
private var _Forward30: ImageVector? = null
