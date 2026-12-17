package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Balance: ImageVector
    get() {
        if (_Balance != null) {
            return _Balance!!
        }
        _Balance = ImageVector.Builder(
            name = "Balance",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(11f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 7.83f)
                curveToRelative(0.85f, -0.3f, 1.53f, -0.98f, 1.83f, -1.83f)
                horizontalLineTo(18f)
                lineToRelative(-3f, 7f)
                curveToRelative(0f, 1.66f, 1.57f, 3f, 3.5f, 3f)
                reflectiveCurveToRelative(3.5f, -1.34f, 3.5f, -3f)
                lineToRelative(-3f, -7f)
                horizontalLineToRelative(2f)
                verticalLineTo(4f)
                horizontalLineToRelative(-6.17f)
                curveToRelative(-0.41f, -1.17f, -1.52f, -2f, -2.83f, -2f)
                reflectiveCurveToRelative(-2.42f, 0.83f, -2.83f, 2f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                lineToRelative(-3f, 7f)
                curveToRelative(0f, 1.66f, 1.57f, 3f, 3.5f, 3f)
                reflectiveCurveTo(9f, 14.66f, 9f, 13f)
                lineTo(6f, 6f)
                horizontalLineToRelative(3.17f)
                curveToRelative(0.3f, 0.85f, 0.98f, 1.53f, 1.83f, 1.83f)
                verticalLineTo(19f)
                horizontalLineTo(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-9f)
                verticalLineTo(7.83f)
                close()
                moveTo(20.37f, 13f)
                horizontalLineToRelative(-3.74f)
                lineToRelative(1.87f, -4.36f)
                lineTo(20.37f, 13f)
                close()
                moveToRelative(-13f, 0f)
                horizontalLineTo(3.63f)
                lineTo(5.5f, 8.64f)
                lineTo(7.37f, 13f)
                close()
                moveTo(12f, 6f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _Balance!!
    }

@Suppress("ObjectPropertyName")
private var _Balance: ImageVector? = null
