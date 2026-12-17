package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PanToolAlt: ImageVector
    get() {
        if (_PanToolAlt != null) {
            return _PanToolAlt!!
        }
        _PanToolAlt = ImageVector.Builder(
            name = "PanToolAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(17.08f, 19f)
                horizontalLineToRelative(-6.55f)
                lineToRelative(-3.7f, -3.78f)
                lineToRelative(4.17f, 0.89f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(6.18f)
                horizontalLineToRelative(1.76f)
                lineTo(18f, 13.56f)
                lineTo(17.08f, 19f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18.89f, 11.77f)
                lineToRelative(-3.8f, -1.67f)
                curveToRelative(-0.13f, -0.06f, -0.28f, -0.1f, -0.44f, -0.1f)
                horizontalLineTo(14f)
                verticalLineTo(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                verticalLineToRelative(8.15f)
                lineToRelative(-1.87f, -0.4f)
                curveToRelative(-0.19f, -0.03f, -1.02f, -0.15f, -1.73f, 0.56f)
                lineTo(4f, 15.22f)
                lineToRelative(5.12f, 5.19f)
                curveToRelative(0.37f, 0.38f, 0.88f, 0.59f, 1.41f, 0.59f)
                horizontalLineToRelative(6.55f)
                curveToRelative(0.98f, 0f, 1.81f, -0.7f, 1.97f, -1.67f)
                lineToRelative(0.92f, -5.44f)
                arcToRelative(2f, 2f, 0f, false, false, -1.08f, -2.12f)
                close()
                moveTo(17.08f, 19f)
                horizontalLineToRelative(-6.55f)
                lineToRelative(-3.7f, -3.78f)
                lineToRelative(4.17f, 0.89f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(6.18f)
                horizontalLineToRelative(1.76f)
                lineTo(18f, 13.56f)
                lineTo(17.08f, 19f)
                close()
            }
        }.build()
        return _PanToolAlt!!
    }

@Suppress("ObjectPropertyName")
private var _PanToolAlt: ImageVector? = null
