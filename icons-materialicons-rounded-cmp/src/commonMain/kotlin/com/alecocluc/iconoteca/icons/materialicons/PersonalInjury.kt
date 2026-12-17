package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PersonalInjury: ImageVector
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
            ) {
                moveTo(8f, 6f)
                curveToRelative(0f, -2.21f, 1.79f, -4f, 4f, -4f)
                reflectiveCurveToRelative(4f, 1.79f, 4f, 4f)
                reflectiveCurveToRelative(-1.79f, 4f, -4f, 4f)
                reflectiveCurveToRelative(-4f, -1.79f, -4f, -4f)
                close()
                moveToRelative(9f, 16f)
                horizontalLineToRelative(1f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-4.78f)
                curveToRelative(0f, -1.12f, -0.61f, -2.15f, -1.61f, -2.66f)
                curveToRelative(-0.43f, -0.22f, -0.9f, -0.43f, -1.39f, -0.62f)
                verticalLineTo(22f)
                close()
                moveToRelative(-4.66f, -5f)
                lineTo(15f, 11.33f)
                curveToRelative(-0.93f, -0.21f, -1.93f, -0.33f, -3f, -0.33f)
                curveToRelative(-2.53f, 0f, -4.71f, 0.7f, -6.39f, 1.56f)
                arcTo(2.97f, 2.97f, 0f, false, false, 4f, 15.22f)
                verticalLineTo(22f)
                horizontalLineToRelative(2.34f)
                curveToRelative(-0.22f, -0.45f, -0.34f, -0.96f, -0.34f, -1.5f)
                curveTo(6f, 18.57f, 7.57f, 17f, 9.5f, 17f)
                horizontalLineToRelative(2.84f)
                close()
                moveTo(10f, 22f)
                lineToRelative(1.41f, -3f)
                horizontalLineTo(9.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                reflectiveCurveTo(8.67f, 22f, 9.5f, 22f)
                horizontalLineToRelative(0.5f)
                close()
            }
        }.build()
        return _PersonalInjury!!
    }

@Suppress("ObjectPropertyName")
private var _PersonalInjury: ImageVector? = null
