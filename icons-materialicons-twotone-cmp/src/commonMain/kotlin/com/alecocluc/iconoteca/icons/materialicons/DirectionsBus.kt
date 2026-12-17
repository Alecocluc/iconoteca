package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.DirectionsBus: ImageVector
    get() {
        if (_DirectionsBus != null) {
            return _DirectionsBus!!
        }
        _DirectionsBus = ImageVector.Builder(
            name = "DirectionsBus",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(17.37f, 17f)
                lineToRelative(0.29f, -0.27f)
                curveToRelative(0.13f, -0.11f, 0.34f, -0.36f, 0.34f, -0.73f)
                verticalLineToRelative(-4f)
                horizontalLineTo(6f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.37f, 0.21f, 0.62f, 0.34f, 0.73f)
                lineToRelative(0.29f, 0.27f)
                horizontalLineToRelative(10.74f)
                close()
                moveTo(8.5f, 16f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveTo(7.67f, 13f, 8.5f, 13f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(9.33f, 16f, 8.5f, 16f)
                close()
                moveToRelative(5.5f, -1.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f)
                close()
                moveTo(12f, 4f)
                curveToRelative(-3.69f, 0f, -5.11f, 0.46f, -5.66f, 0.99f)
                horizontalLineToRelative(11.31f)
                curveTo(17.11f, 4.46f, 15.69f, 4f, 12f, 4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 21f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1.78f)
                curveToRelative(0.61f, -0.55f, 1f, -1.34f, 1f, -2.22f)
                verticalLineTo(6f)
                curveToRelative(0f, -3.5f, -3.58f, -4f, -8f, -4f)
                reflectiveCurveToRelative(-8f, 0.5f, -8f, 4f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 0.88f, 0.39f, 1.67f, 1f, 2.22f)
                verticalLineTo(20f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                close()
                moveTo(12f, 4f)
                curveToRelative(3.69f, 0f, 5.11f, 0.46f, 5.66f, 0.99f)
                horizontalLineTo(6.34f)
                curveTo(6.89f, 4.46f, 8.31f, 4f, 12f, 4f)
                close()
                moveTo(6f, 6.99f)
                horizontalLineToRelative(12f)
                verticalLineTo(10f)
                horizontalLineTo(6f)
                verticalLineTo(6.99f)
                close()
                moveTo(8f, 17f)
                horizontalLineTo(6.63f)
                lineToRelative(-0.29f, -0.27f)
                arcTo(0.968f, 0.968f, 0f, false, true, 6f, 16f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.37f, -0.21f, 0.62f, -0.34f, 0.73f)
                lineToRelative(-0.29f, 0.27f)
                horizontalLineTo(8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 14.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 14.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                close()
            }
        }.build()
        return _DirectionsBus!!
    }

@Suppress("ObjectPropertyName")
private var _DirectionsBus: ImageVector? = null
