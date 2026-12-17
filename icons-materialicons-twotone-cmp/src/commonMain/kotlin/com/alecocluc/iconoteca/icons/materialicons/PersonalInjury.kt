package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PersonalInjury: ImageVector
    get() {
        if (_PersonalInjury != null) {
            return _PersonalInjury!!
        }
        _PersonalInjury = ImageVector.Builder(
            name = "PersonalInjury",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 4f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(-1.06f, 16f)
                horizontalLineTo(9.75f)
                curveToRelative(-0.41f, 0f, -0.75f, -0.34f, -0.75f, -0.75f)
                reflectiveCurveToRelative(0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(1.89f)
                lineToRelative(-0.7f, 1.5f)
                close()
                moveTo(18f, 20f)
                horizontalLineToRelative(-4.85f)
                lineToRelative(2.94f, -6.27f)
                curveToRelative(0.54f, 0.2f, 1.01f, 0.41f, 1.4f, 0.61f)
                curveToRelative(0.31f, 0.16f, 0.51f, 0.5f, 0.51f, 0.88f)
                verticalLineTo(20f)
                close()
                moveToRelative(-8.25f, 2f)
                curveTo(8.23f, 22f, 7f, 20.77f, 7f, 19.25f)
                reflectiveCurveToRelative(1.23f, -2.75f, 2.75f, -2.75f)
                horizontalLineToRelative(2.83f)
                lineToRelative(1.55f, -3.3f)
                curveToRelative(-0.66f, -0.13f, -1.37f, -0.2f, -2.13f, -0.2f)
                curveToRelative(-2.37f, 0f, -4.29f, 0.73f, -5.48f, 1.34f)
                curveToRelative(-0.32f, 0.16f, -0.52f, 0.5f, -0.52f, 0.88f)
                verticalLineTo(22f)
                horizontalLineToRelative(3.75f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 10f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                reflectiveCurveToRelative(-1.79f, -4f, -4f, -4f)
                reflectiveCurveToRelative(-4f, 1.79f, -4f, 4f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                close()
                moveToRelative(0f, -6f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(6.39f, 8.56f)
                curveTo(16.71f, 11.7f, 14.53f, 11f, 12f, 11f)
                reflectiveCurveToRelative(-4.71f, 0.7f, -6.39f, 1.56f)
                arcTo(2.97f, 2.97f, 0f, false, false, 4f, 15.22f)
                verticalLineTo(22f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-6.78f)
                curveToRelative(0f, -0.38f, 0.2f, -0.72f, 0.52f, -0.88f)
                curveTo(7.71f, 13.73f, 9.63f, 13f, 12f, 13f)
                curveToRelative(0.76f, 0f, 1.47f, 0.07f, 2.13f, 0.2f)
                lineToRelative(-1.55f, 3.3f)
                horizontalLineTo(9.75f)
                curveTo(8.23f, 16.5f, 7f, 17.73f, 7f, 19.25f)
                reflectiveCurveTo(8.23f, 22f, 9.75f, 22f)
                horizontalLineTo(18f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-4.78f)
                curveToRelative(0f, -1.12f, -0.61f, -2.15f, -1.61f, -2.66f)
                close()
                moveTo(10.94f, 20f)
                horizontalLineTo(9.75f)
                curveToRelative(-0.41f, 0f, -0.75f, -0.34f, -0.75f, -0.75f)
                reflectiveCurveToRelative(0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(1.89f)
                lineToRelative(-0.7f, 1.5f)
                close()
                moveTo(18f, 20f)
                horizontalLineToRelative(-4.85f)
                lineToRelative(2.94f, -6.27f)
                curveToRelative(0.54f, 0.2f, 1.01f, 0.41f, 1.4f, 0.61f)
                curveToRelative(0.31f, 0.16f, 0.51f, 0.5f, 0.51f, 0.88f)
                verticalLineTo(20f)
                close()
            }
        }.build()
        return _PersonalInjury!!
    }

@Suppress("ObjectPropertyName")
private var _PersonalInjury: ImageVector? = null
