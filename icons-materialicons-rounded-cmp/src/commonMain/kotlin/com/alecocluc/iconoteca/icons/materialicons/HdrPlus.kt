package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.HdrPlus: ImageVector
    get() {
        if (_HdrPlus != null) {
            return _HdrPlus!!
        }
        _HdrPlus = ImageVector.Builder(
            name = "HdrPlus",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 14.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(6f, -7f)
                horizontalLineTo(16f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-1.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(0f, 13.5f)
                curveToRelative(0f, 0.6f, -0.4f, 1.1f, -0.9f, 1.4f)
                lineToRelative(0.49f, 1.13f)
                curveToRelative(0.2f, 0.46f, -0.14f, 0.97f, -0.64f, 0.97f)
                arcToRelative(0.69f, 0.69f, 0f, false, true, -0.63f, -0.41f)
                lineTo(9.6f, 17f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(1.31f)
                curveToRelative(0f, 0.38f, -0.31f, 0.69f, -0.69f, 0.69f)
                horizontalLineToRelative(-0.12f)
                curveToRelative(-0.38f, 0f, -0.69f, -0.31f, -0.69f, -0.69f)
                verticalLineTo(14f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.82f, 0f, 1.5f, 0.68f, 1.5f, 1.5f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(-0.75f, -3.5f)
                curveToRelative(-0.41f, 0f, -0.75f, -0.34f, -0.75f, -0.75f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                reflectiveCurveTo(7f, 11.66f, 7f, 11.25f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                reflectiveCurveToRelative(0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(2f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                reflectiveCurveToRelative(0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                close()
                moveToRelative(5.5f, 4f)
                horizontalLineTo(16f)
                verticalLineToRelative(0.75f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                reflectiveCurveToRelative(-0.75f, -0.34f, -0.75f, -0.75f)
                verticalLineTo(16f)
                horizontalLineToRelative(-0.75f)
                curveToRelative(-0.41f, 0f, -0.75f, -0.34f, -0.75f, -0.75f)
                reflectiveCurveToRelative(0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(0.75f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                reflectiveCurveToRelative(0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(0.74f)
                horizontalLineToRelative(0.75f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(0.01f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                close()
                moveToRelative(0.75f, -5.5f)
                curveToRelative(0f, 0.82f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2.5f)
                curveToRelative(-0.28f, 0f, -0.5f, -0.22f, -0.5f, -0.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(16f)
                curveToRelative(0.83f, 0f, 1.5f, 0.68f, 1.5f, 1.5f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _HdrPlus!!
    }

@Suppress("ObjectPropertyName")
private var _HdrPlus: ImageVector? = null
