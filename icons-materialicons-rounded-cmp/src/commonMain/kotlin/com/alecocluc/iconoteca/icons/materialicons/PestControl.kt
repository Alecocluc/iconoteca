package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PestControl: ImageVector
    get() {
        if (_PestControl != null) {
            return _PestControl!!
        }
        _PestControl = ImageVector.Builder(
            name = "PestControl",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 14f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-2.07f)
                curveToRelative(-0.05f, -0.39f, -0.12f, -0.77f, -0.22f, -1.14f)
                lineToRelative(1.72f, -0.99f)
                curveToRelative(0.48f, -0.28f, 0.64f, -0.89f, 0.37f, -1.37f)
                arcToRelative(1.01f, 1.01f, 0f, false, false, -1.37f, -0.37f)
                lineToRelative(-1.51f, 0.87f)
                curveToRelative(-0.28f, -0.48f, -0.62f, -0.91f, -0.99f, -1.29f)
                curveToRelative(0.04f, -0.23f, 0.07f, -0.46f, 0.07f, -0.71f)
                curveToRelative(0f, -0.8f, -0.24f, -1.55f, -0.65f, -2.18f)
                lineToRelative(0.94f, -0.94f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, -1.41f)
                lineToRelative(-1.02f, 1.02f)
                curveToRelative(-1.68f, -0.89f, -3.1f, -0.33f, -3.73f, 0f)
                lineTo(9.12f, 3.46f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(0.94f, 0.94f)
                curveTo(8.24f, 6.45f, 8f, 7.2f, 8f, 8f)
                curveToRelative(0f, 0.25f, 0.03f, 0.48f, 0.07f, 0.72f)
                curveToRelative(-0.37f, 0.38f, -0.71f, 0.81f, -0.99f, 1.28f)
                lineToRelative(-1.51f, -0.87f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.36f, 0.37f)
                curveToRelative(-0.28f, 0.48f, -0.11f, 1.09f, 0.37f, 1.37f)
                lineToRelative(1.72f, 0.99f)
                curveToRelative(-0.1f, 0.37f, -0.17f, 0.75f, -0.22f, 1.14f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(2.07f)
                curveToRelative(0.05f, 0.39f, 0.12f, 0.77f, 0.22f, 1.14f)
                lineToRelative(-1.72f, 0.99f)
                curveToRelative(-0.48f, 0.28f, -0.64f, 0.89f, -0.37f, 1.37f)
                curveToRelative(0.28f, 0.48f, 0.89f, 0.64f, 1.37f, 0.37f)
                lineTo(7.08f, 18f)
                curveToRelative(1.08f, 1.81f, 2.88f, 3f, 4.92f, 3f)
                reflectiveCurveToRelative(3.84f, -1.19f, 4.92f, -3f)
                lineToRelative(1.51f, 0.87f)
                curveToRelative(0.48f, 0.28f, 1.09f, 0.11f, 1.37f, -0.37f)
                reflectiveCurveToRelative(0.11f, -1.09f, -0.37f, -1.37f)
                lineToRelative(-1.72f, -0.99f)
                curveToRelative(0.1f, -0.37f, 0.17f, -0.75f, 0.22f, -1.14f)
                horizontalLineTo(20f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                close()
                moveToRelative(-9f, 3f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _PestControl!!
    }

@Suppress("ObjectPropertyName")
private var _PestControl: ImageVector? = null
