package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.WorkHistory: ImageVector
    get() {
        if (_WorkHistory != null) {
            return _WorkHistory!!
        }
        _WorkHistory = ImageVector.Builder(
            name = "WorkHistory",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.66f, 11.13f)
                curveToRelative(2f, -0.37f, 3.88f, 0.11f, 5.34f, 1.13f)
                verticalLineTo(6f)
                horizontalLineToRelative(-6f)
                verticalLineTo(2f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                horizontalLineTo(2f)
                verticalLineToRelative(15f)
                horizontalLineToRelative(9.68f)
                arcToRelative(7f, 7f, 0f, false, true, -0.52f, -4.51f)
                curveToRelative(0.59f, -2.7f, 2.78f, -4.86f, 5.5f, -5.36f)
                close()
                moveTo(10f, 4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4f)
                verticalLineTo(4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 13f)
                curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 5f)
                reflectiveCurveToRelative(2.24f, 5f, 5f, 5f)
                reflectiveCurveToRelative(5f, -2.24f, 5f, -5f)
                reflectiveCurveToRelative(-2.24f, -5f, -5f, -5f)
                close()
                moveToRelative(1.65f, 7.35f)
                lineTo(17.5f, 18.2f)
                verticalLineTo(15f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.79f)
                lineToRelative(1.85f, 1.85f)
                lineToRelative(-0.7f, 0.71f)
                close()
            }
        }.build()
        return _WorkHistory!!
    }

@Suppress("ObjectPropertyName")
private var _WorkHistory: ImageVector? = null
