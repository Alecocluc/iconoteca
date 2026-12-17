package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.MinorCrash: ImageVector
    get() {
        if (_MinorCrash != null) {
            return _MinorCrash!!
        }
        _MinorCrash = ImageVector.Builder(
            name = "MinorCrash",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.92f, 9.01f)
                curveTo(18.72f, 8.42f, 18.16f, 8f, 17.5f, 8f)
                horizontalLineToRelative(-11f)
                curveToRelative(-0.66f, 0f, -1.21f, 0.42f, -1.42f, 1.01f)
                lineTo(3f, 15f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-8f)
                lineToRelative(-2.08f, -5.99f)
                close()
                moveTo(6.85f, 10f)
                horizontalLineToRelative(10.29f)
                lineToRelative(1.04f, 3f)
                horizontalLineTo(5.81f)
                lineToRelative(1.04f, -3f)
                close()
                moveTo(19f, 20f)
                horizontalLineTo(5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(5f)
                close()
                moveTo(6f, 17.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(8.33f, 19f, 7.5f, 19f)
                reflectiveCurveTo(6f, 18.33f, 6f, 17.5f)
                close()
                moveToRelative(9f, 0f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f)
                close()
                moveTo(9.41f, 5f)
                lineTo(8f, 6.41f)
                lineToRelative(-3f, -3f)
                lineTo(6.41f, 2f)
                lineToRelative(3f, 3f)
                close()
                moveTo(16f, 6.41f)
                lineTo(14.59f, 5f)
                lineToRelative(3f, -3f)
                lineTo(19f, 3.41f)
                lineToRelative(-3f, 3f)
                close()
                moveTo(13f, 5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(0f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _MinorCrash!!
    }

@Suppress("ObjectPropertyName")
private var _MinorCrash: ImageVector? = null
