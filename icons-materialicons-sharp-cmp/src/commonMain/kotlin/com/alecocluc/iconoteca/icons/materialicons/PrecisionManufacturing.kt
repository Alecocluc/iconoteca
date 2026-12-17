package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PrecisionManufacturing: ImageVector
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
                moveTo(14f, 10f)
                verticalLineToRelative(-0.18f)
                lineToRelative(2.01f, 2.01f)
                lineToRelative(5.23f, -2.44f)
                lineToRelative(-0.63f, -1.36f)
                lineToRelative(-4.28f, 2f)
                lineTo(14f, 7.7f)
                verticalLineTo(6.3f)
                lineToRelative(2.33f, -2.33f)
                lineToRelative(4.28f, 2f)
                lineToRelative(0.63f, -1.36f)
                lineToRelative(-5.23f, -2.44f)
                lineTo(14f, 4.18f)
                verticalLineTo(4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineTo(8.82f)
                curveTo(8.4f, 4.84f, 7.3f, 4f, 6f, 4f)
                curveTo(4.34f, 4f, 3f, 5.34f, 3f, 7f)
                curveToRelative(0f, 1.1f, 0.6f, 2.05f, 1.48f, 2.58f)
                lineTo(7.08f, 18f)
                horizontalLineTo(4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(13f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-3.62f)
                lineTo(8.41f, 8.76f)
                curveToRelative(0.17f, -0.23f, 0.31f, -0.48f, 0.41f, -0.76f)
                horizontalLineTo(12f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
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
