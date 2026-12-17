package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AddLink: ImageVector
    get() {
        if (_AddLink != null) {
            return _AddLink!!
        }
        _AddLink = ImageVector.Builder(
            name = "AddLink",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 11f)
                horizontalLineToRelative(6f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                horizontalLineTo(9f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
                moveToRelative(11.93f, 1f)
                curveToRelative(0.62f, 0f, 1.07f, -0.59f, 0.93f, -1.19f)
                arcTo(5.008f, 5.008f, 0f, false, false, 17f, 7f)
                horizontalLineToRelative(-3.05f)
                curveToRelative(-0.52f, 0f, -0.95f, 0.43f, -0.95f, 0.95f)
                reflectiveCurveToRelative(0.43f, 0.95f, 0.95f, 0.95f)
                horizontalLineTo(17f)
                curveToRelative(1.45f, 0f, 2.67f, 1f, 3.01f, 2.34f)
                curveToRelative(0.11f, 0.44f, 0.47f, 0.76f, 0.92f, 0.76f)
                close()
                moveToRelative(-16.97f, -0.62f)
                curveTo(4.24f, 9.91f, 5.62f, 8.9f, 7.12f, 8.9f)
                horizontalLineToRelative(2.93f)
                curveToRelative(0.52f, 0f, 0.95f, -0.43f, 0.95f, -0.95f)
                reflectiveCurveTo(10.57f, 7f, 10.05f, 7f)
                horizontalLineTo(7.22f)
                curveToRelative(-2.61f, 0f, -4.94f, 1.91f, -5.19f, 4.51f)
                arcTo(4.995f, 4.995f, 0f, false, false, 7f, 17f)
                horizontalLineToRelative(3.05f)
                curveToRelative(0.52f, 0f, 0.95f, -0.43f, 0.95f, -0.95f)
                reflectiveCurveToRelative(-0.43f, -0.95f, -0.95f, -0.95f)
                horizontalLineTo(7f)
                arcToRelative(3.11f, 3.11f, 0f, false, true, -3.04f, -3.72f)
                close()
                moveTo(18f, 12f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
            }
        }.build()
        return _AddLink!!
    }

@Suppress("ObjectPropertyName")
private var _AddLink: ImageVector? = null
