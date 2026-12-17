package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Blind: ImageVector
    get() {
        if (_Blind != null) {
            return _Blind!!
        }
        _Blind = ImageVector.Builder(
            name = "Blind",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.41f, 3.5f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.04f, 7.12f)
                curveToRelative(-0.17f, -0.35f, -0.44f, -0.65f, -0.8f, -0.85f)
                arcToRelative(1.98f, 1.98f, 0f, false, false, -1.93f, -0.03f)
                verticalLineToRelative(-0.01f)
                lineToRelative(-4.39f, 2.5f)
                curveToRelative(-0.62f, 0.35f, -1.01f, 1.01f, -1.01f, 1.73f)
                verticalLineTo(13f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-2.54f)
                lineToRelative(1.5f, -0.85f)
                curveToRelative(-0.32f, 1.1f, -0.5f, 2.24f, -0.5f, 3.39f)
                verticalLineToRelative(5.33f)
                lineToRelative(-2f, 2.67f)
                curveToRelative(-0.33f, 0.44f, -0.24f, 1.07f, 0.2f, 1.4f)
                curveToRelative(0.44f, 0.33f, 1.07f, 0.24f, 1.4f, -0.2f)
                lineToRelative(2.04f, -2.72f)
                curveToRelative(0.23f, -0.31f, 0.37f, -0.69f, 0.4f, -1.08f)
                lineToRelative(0.18f, -2.94f)
                lineTo(10.91f, 18f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-4.87f)
                curveToRelative(0f, -0.41f, -0.13f, -0.81f, -0.36f, -1.15f)
                lineToRelative(-1.6f, -2.29f)
                verticalLineToRelative(-0.01f)
                curveToRelative(-0.11f, -1.16f, 0.07f, -2.32f, 0.46f, -3.4f)
                curveToRelative(0.75f, 1.14f, 1.88f, 1.98f, 3.2f, 2.41f)
                lineToRelative(5.7f, 9.87f)
                curveToRelative(0.14f, 0.24f, 0.44f, 0.32f, 0.68f, 0.18f)
                curveToRelative(0.24f, -0.14f, 0.32f, -0.44f, 0.18f, -0.68f)
                lineTo(15.92f, 13f)
                curveToRelative(0.54f, 0f, 0.98f, -0.44f, 0.98f, -0.98f)
                verticalLineToRelative(-0.05f)
                curveToRelative(0f, -0.5f, -0.37f, -0.94f, -0.87f, -0.99f)
                curveToRelative(-0.95f, -0.1f, -2.37f, -0.52f, -3.21f, -2.18f)
            }
        }.build()
        return _Blind!!
    }

@Suppress("ObjectPropertyName")
private var _Blind: ImageVector? = null
