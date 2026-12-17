package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PersonSearch: ImageVector
    get() {
        if (_PersonSearch != null) {
            return _PersonSearch!!
        }
        _PersonSearch = ImageVector.Builder(
            name = "PersonSearch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 18f)
                curveToRelative(0.22f, -0.72f, 3.31f, -2f, 6f, -2f)
                curveToRelative(0f, -0.7f, 0.13f, -1.37f, 0.35f, -1.99f)
                curveTo(7.62f, 13.91f, 2f, 15.27f, 2f, 18f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(9.54f)
                curveToRelative(-0.52f, -0.58f, -0.93f, -1.25f, -1.19f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(6f, -5f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                reflectiveCurveToRelative(-1.79f, -4f, -4f, -4f)
                reflectiveCurveToRelative(-4f, 1.79f, -4f, 4f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                close()
                moveToRelative(0f, -6f)
                arcToRelative(2f, 2f, 0f, true, true, 0.001f, 3.999f)
                arcTo(2f, 2f, 0f, false, true, 10f, 7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(10.35f, 18f)
                reflectiveCurveToRelative(-0.35f, -0.79f, -0.35f, -2f)
                curveToRelative(-2.69f, 0f, -5.77f, 1.28f, -6f, 2f)
                horizontalLineToRelative(6.35f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.43f, 18.02f)
                curveToRelative(0.36f, -0.59f, 0.57f, -1.28f, 0.57f, -2.02f)
                curveToRelative(0f, -2.21f, -1.79f, -4f, -4f, -4f)
                reflectiveCurveToRelative(-4f, 1.79f, -4f, 4f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                curveToRelative(0.74f, 0f, 1.43f, -0.22f, 2.02f, -0.57f)
                lineTo(20.59f, 22f)
                lineTo(22f, 20.59f)
                curveToRelative(-1.5f, -1.5f, -0.79f, -0.8f, -2.57f, -2.57f)
                close()
                moveTo(16f, 18f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(8f, 9f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
        }.build()
        return _PersonSearch!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSearch: ImageVector? = null
