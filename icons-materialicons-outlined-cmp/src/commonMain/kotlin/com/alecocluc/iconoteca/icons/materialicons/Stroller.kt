package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Stroller: ImageVector
    get() {
        if (_Stroller != null) {
            return _Stroller!!
        }
        _Stroller = ImageVector.Builder(
            name = "Stroller",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 20f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                close()
                moveTo(6f, 18f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(9f, -9.34f)
                lineTo(9.6f, 15f)
                horizontalLineTo(15f)
                verticalLineTo(8.66f)
                moveTo(18.65f, 3f)
                curveTo(20.52f, 3f, 22f, 4.56f, 22f, 6.48f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-0.52f)
                curveTo(20f, 5.66f, 19.42f, 5f, 18.65f, 5f)
                curveToRelative(-0.68f, 0f, -1.07f, 0.59f, -1.65f, 1.27f)
                verticalLineTo(15f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineTo(7.43f)
                curveToRelative(-0.85f, 0f, -1.31f, -1f, -0.76f, -1.65f)
                lineToRelative(8.8f, -10.32f)
                curveTo(16.11f, 4.27f, 16.99f, 3f, 18.65f, 3f)
                close()
                moveTo(10f, 5f)
                curveToRelative(-0.65f, 0f, -1.29f, 0.09f, -1.91f, 0.27f)
                lineToRelative(1.4f, 1.4f)
                lineToRelative(1.37f, -1.61f)
                arcTo(6.11f, 6.11f, 0f, false, false, 10f, 5f)
                moveToRelative(0f, -2f)
                curveToRelative(1.56f, 0f, 3.03f, 0.4f, 4.3f, 1.1f)
                lineTo(9.6f, 9.61f)
                lineTo(4.72f, 4.72f)
                arcTo(8.962f, 8.962f, 0f, false, true, 10f, 3f)
                close()
            }
        }.build()
        return _Stroller!!
    }

@Suppress("ObjectPropertyName")
private var _Stroller: ImageVector? = null
