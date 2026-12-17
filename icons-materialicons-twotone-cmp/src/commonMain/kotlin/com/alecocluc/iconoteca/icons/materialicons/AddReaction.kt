package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.AddReaction: ImageVector
    get() {
        if (_AddReaction != null) {
            return _AddReaction!!
        }
        _AddReaction = ImageVector.Builder(
            name = "AddReaction",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(19.41f, 9f)
                horizontalLineTo(18f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2f)
                verticalLineTo(5.08f)
                arcTo(7.979f, 7.979f, 0f, false, false, 12f, 4f)
                curveToRelative(-4.42f, 0f, -8f, 3.58f, -8f, 8f)
                reflectiveCurveToRelative(3.58f, 8f, 8f, 8f)
                reflectiveCurveToRelative(8f, -3.58f, 8f, -8f)
                curveToRelative(0f, -1.06f, -0.21f, -2.07f, -0.59f, -3f)
                close()
                moveTo(15.5f, 8f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                close()
                moveToRelative(-7f, 0f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(9.33f, 11f, 8.5f, 11f)
                reflectiveCurveTo(7f, 10.33f, 7f, 9.5f)
                reflectiveCurveTo(7.67f, 8f, 8.5f, 8f)
                close()
                moveToRelative(3.5f, 9.5f)
                curveToRelative(-2.33f, 0f, -4.31f, -1.46f, -5.11f, -3.5f)
                horizontalLineToRelative(10.22f)
                curveToRelative(-0.8f, 2.04f, -2.78f, 3.5f, -5.11f, 3.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 9.5f)
                curveTo(7f, 8.67f, 7.67f, 8f, 8.5f, 8f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(9.33f, 11f, 8.5f, 11f)
                reflectiveCurveTo(7f, 10.33f, 7f, 9.5f)
                close()
                moveToRelative(5f, 8f)
                curveToRelative(2.33f, 0f, 4.31f, -1.46f, 5.11f, -3.5f)
                horizontalLineTo(6.89f)
                curveToRelative(0.8f, 2.04f, 2.78f, 3.5f, 5.11f, 3.5f)
                close()
                moveToRelative(3.5f, -6.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                reflectiveCurveTo(16.33f, 8f, 15.5f, 8f)
                reflectiveCurveTo(14f, 8.67f, 14f, 9.5f)
                reflectiveCurveToRelative(0.67f, 1.5f, 1.5f, 1.5f)
                close()
                moveTo(22f, 1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                horizontalLineToRelative(-2f)
                verticalLineTo(1f)
                close()
                moveToRelative(-2f, 11f)
                curveToRelative(0f, 4.42f, -3.58f, 8f, -8f, 8f)
                reflectiveCurveToRelative(-8f, -3.58f, -8f, -8f)
                reflectiveCurveToRelative(3.58f, -8f, 8f, -8f)
                curveToRelative(1.46f, 0f, 2.82f, 0.4f, 4f, 1.08f)
                verticalLineTo(2.84f)
                arcTo(9.929f, 9.929f, 0f, false, false, 11.99f, 2f)
                curveTo(6.47f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.47f, 10f, 9.99f, 10f)
                curveTo(17.52f, 22f, 22f, 17.52f, 22f, 12f)
                curveToRelative(0f, -1.05f, -0.17f, -2.05f, -0.47f, -3f)
                horizontalLineTo(19.4f)
                curveToRelative(0.38f, 0.93f, 0.6f, 1.94f, 0.6f, 3f)
                close()
            }
        }.build()
        return _AddReaction!!
    }

@Suppress("ObjectPropertyName")
private var _AddReaction: ImageVector? = null
