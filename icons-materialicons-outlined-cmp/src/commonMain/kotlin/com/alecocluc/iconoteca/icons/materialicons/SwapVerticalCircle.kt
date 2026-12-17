package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SwapVerticalCircle: ImageVector
    get() {
        if (_SwapVerticalCircle != null) {
            return _SwapVerticalCircle!!
        }
        _SwapVerticalCircle = ImageVector.Builder(
            name = "SwapVerticalCircle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(0f, 18f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                reflectiveCurveToRelative(3.59f, -8f, 8f, -8f)
                reflectiveCurveToRelative(8f, 3.59f, 8f, 8f)
                reflectiveCurveToRelative(-3.59f, 8f, -8f, 8f)
                close()
                moveTo(6.5f, 9f)
                lineTo(10f, 5.5f)
                lineTo(13.5f, 9f)
                horizontalLineTo(11f)
                verticalLineToRelative(4f)
                horizontalLineTo(9f)
                verticalLineTo(9f)
                close()
                moveToRelative(11f, 6f)
                lineTo(14f, 18.5f)
                lineTo(10.5f, 15f)
                horizontalLineTo(13f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                close()
            }
        }.build()
        return _SwapVerticalCircle!!
    }

@Suppress("ObjectPropertyName")
private var _SwapVerticalCircle: ImageVector? = null
