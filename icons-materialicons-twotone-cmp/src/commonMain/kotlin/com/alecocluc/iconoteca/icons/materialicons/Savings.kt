package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Savings: ImageVector
    get() {
        if (_Savings != null) {
            return _Savings!!
        }
        _Savings = ImageVector.Builder(
            name = "Savings",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(19f, 9.5f)
                lineTo(15.5f, 6f)
                curveToRelative(0f, -0.65f, 0.09f, -1.29f, 0.26f, -1.91f)
                curveToRelative(-0.97f, 0.25f, -1.76f, 0.97f, -2.09f, 1.91f)
                horizontalLineTo(7.5f)
                curveTo(5.57f, 6f, 4f, 7.57f, 4f, 9.5f)
                curveToRelative(0f, 1.88f, 1.22f, 6.65f, 2.01f, 9.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2.01f)
                lineToRelative(1.55f, -5.15f)
                lineToRelative(2.44f, -0.82f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-1f)
                close()
                moveTo(13f, 9f)
                horizontalLineTo(8f)
                verticalLineTo(7f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(3f, 2f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 10f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                close()
                moveTo(8f, 9f)
                horizontalLineToRelative(5f)
                verticalLineTo(7f)
                horizontalLineTo(8f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(14f, -1.5f)
                verticalLineToRelative(6.97f)
                lineToRelative(-2.82f, 0.94f)
                lineTo(17.5f, 21f)
                horizontalLineTo(12f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineTo(4.5f)
                reflectiveCurveTo(2f, 12.54f, 2f, 9.5f)
                reflectiveCurveTo(4.46f, 4f, 7.5f, 4f)
                horizontalLineToRelative(5f)
                curveToRelative(0.91f, -1.21f, 2.36f, -2f, 4f, -2f)
                arcToRelative(1.498f, 1.498f, 0f, false, true, 1.38f, 2.08f)
                curveToRelative(-0.14f, 0.34f, -0.26f, 0.73f, -0.32f, 1.15f)
                lineToRelative(2.27f, 2.27f)
                horizontalLineTo(22f)
                close()
                moveToRelative(-2f, 2f)
                horizontalLineToRelative(-1f)
                lineTo(15.5f, 6f)
                curveToRelative(0f, -0.65f, 0.09f, -1.29f, 0.26f, -1.91f)
                curveToRelative(-0.97f, 0.25f, -1.76f, 0.97f, -2.09f, 1.91f)
                horizontalLineTo(7.5f)
                curveTo(5.57f, 6f, 4f, 7.57f, 4f, 9.5f)
                curveToRelative(0f, 1.88f, 1.22f, 6.65f, 2.01f, 9.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2.01f)
                lineToRelative(1.55f, -5.15f)
                lineToRelative(2.44f, -0.82f)
                verticalLineTo(9.5f)
                close()
            }
        }.build()
        return _Savings!!
    }

@Suppress("ObjectPropertyName")
private var _Savings: ImageVector? = null
