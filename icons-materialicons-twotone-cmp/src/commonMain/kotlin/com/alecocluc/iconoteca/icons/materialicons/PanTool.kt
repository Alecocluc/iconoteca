package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PanTool: ImageVector
    get() {
        if (_PanTool != null) {
            return _PanTool!!
        }
        _PanTool = ImageVector.Builder(
            name = "PanTool",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(19.5f, 5.65f)
                curveToRelative(-0.28f, 0f, -0.5f, 0.22f, -0.5f, 0.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(-2f)
                verticalLineTo(3.42f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                reflectiveCurveToRelative(-0.5f, 0.22f, -0.5f, 0.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(-2f)
                verticalLineTo(2.51f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                reflectiveCurveToRelative(-0.5f, 0.22f, -0.5f, 0.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(-2f)
                verticalLineTo(4.79f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                reflectiveCurveToRelative(-0.5f, 0.23f, -0.5f, 0.5f)
                verticalLineToRelative(12.87f)
                lineToRelative(-5.35f, -2.83f)
                lineToRelative(-0.51f, 0.45f)
                lineToRelative(5.86f, 6.1f)
                curveToRelative(0.38f, 0.39f, 0.9f, 0.62f, 1.44f, 0.62f)
                horizontalLineTo(18f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6.15f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.5f, 3.65f)
                curveToRelative(-0.17f, 0f, -0.34f, 0.02f, -0.5f, 0.05f)
                verticalLineToRelative(-0.28f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                curveToRelative(-0.33f, 0f, -0.65f, 0.06f, -0.94f, 0.18f)
                arcToRelative(2.494f, 2.494f, 0f, false, false, -4.55f, 1.24f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8f, 4.79f)
                verticalLineToRelative(9.55f)
                lineToRelative(-2.41f, -1.28f)
                curveToRelative(-0.73f, -0.39f, -1.64f, -0.28f, -2.26f, 0.27f)
                lineToRelative(-2.07f, 1.83f)
                lineToRelative(7.3f, 7.61f)
                curveToRelative(0.75f, 0.78f, 1.8f, 1.23f, 2.89f, 1.23f)
                horizontalLineTo(18f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                verticalLineTo(6.15f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                close()
                moveTo(20f, 20f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineToRelative(-6.55f)
                curveToRelative(-0.54f, 0f, -1.07f, -0.22f, -1.44f, -0.62f)
                lineToRelative(-5.86f, -6.11f)
                lineToRelative(0.51f, -0.45f)
                lineTo(10f, 17.66f)
                verticalLineTo(4.79f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                reflectiveCurveToRelative(0.5f, 0.23f, 0.5f, 0.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(2f)
                verticalLineTo(2.51f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(2f)
                verticalLineTo(3.42f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(2f)
                verticalLineTo(6.15f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(20f)
                close()
            }
        }.build()
        return _PanTool!!
    }

@Suppress("ObjectPropertyName")
private var _PanTool: ImageVector? = null
