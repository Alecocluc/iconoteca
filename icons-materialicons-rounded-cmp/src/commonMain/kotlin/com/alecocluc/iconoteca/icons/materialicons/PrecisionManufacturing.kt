package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PrecisionManufacturing: ImageVector
    get() {
        if (_PrecisionManufacturing != null) {
            return _PrecisionManufacturing!!
        }
        _PrecisionManufacturing = ImageVector.Builder(
            name = "PrecisionManufacturing",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19.93f, 8.35f)
                lineToRelative(-3.6f, 1.68f)
                lineTo(14f, 7.7f)
                verticalLineTo(6.3f)
                lineToRelative(2.33f, -2.33f)
                lineToRelative(3.6f, 1.68f)
                curveToRelative(0.38f, 0.18f, 0.82f, 0.01f, 1f, -0.36f)
                curveToRelative(0.18f, -0.38f, 0.01f, -0.82f, -0.36f, -1f)
                lineToRelative(-3.92f, -1.83f)
                arcToRelative(0.993f, 0.993f, 0f, false, false, -1.13f, 0.2f)
                lineTo(13.78f, 4.4f)
                arcTo(0.975f, 0.975f, 0f, false, false, 13f, 4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineTo(8.82f)
                curveTo(8.34f, 4.66f, 6.96f, 3.75f, 5.4f, 4.06f)
                curveToRelative(-1.17f, 0.23f, -2.13f, 1.19f, -2.35f, 2.36f)
                curveToRelative(-0.25f, 1.34f, 0.4f, 2.54f, 1.43f, 3.16f)
                lineTo(7.08f, 18f)
                horizontalLineTo(5.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                reflectiveCurveTo(4.67f, 21f, 5.5f, 21f)
                horizontalLineToRelative(10f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                reflectiveCurveToRelative(-0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-2.12f)
                lineTo(8.41f, 8.77f)
                curveToRelative(0.17f, -0.24f, 0.31f, -0.49f, 0.41f, -0.77f)
                horizontalLineTo(12f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                curveToRelative(0.32f, 0f, 0.6f, -0.16f, 0.78f, -0.4f)
                lineToRelative(1.74f, 1.74f)
                curveToRelative(0.3f, 0.3f, 0.75f, 0.38f, 1.13f, 0.2f)
                lineToRelative(3.92f, -1.83f)
                curveToRelative(0.38f, -0.18f, 0.54f, -0.62f, 0.36f, -1f)
                arcToRelative(0.753f, 0.753f, 0f, false, false, -1f, -0.36f)
                close()
                moveTo(6f, 8f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _PrecisionManufacturing!!
    }

@Suppress("ObjectPropertyName")
private var _PrecisionManufacturing: ImageVector? = null
