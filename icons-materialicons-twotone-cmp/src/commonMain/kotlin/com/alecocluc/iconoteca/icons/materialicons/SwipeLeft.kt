package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SwipeLeft: ImageVector
    get() {
        if (_SwipeLeft != null) {
            return _SwipeLeft!!
        }
        _SwipeLeft = ImageVector.Builder(
            name = "SwipeLeft",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(17.08f, 21f)
                horizontalLineToRelative(-6.55f)
                lineToRelative(-3.7f, -3.78f)
                lineToRelative(4.17f, 0.89f)
                verticalLineTo(7.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(6.18f)
                horizontalLineToRelative(1.76f)
                lineTo(18f, 15.56f)
                lineTo(17.08f, 21f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18.89f, 13.77f)
                lineToRelative(-3.8f, -1.67f)
                curveToRelative(-0.13f, -0.06f, -0.28f, -0.1f, -0.44f, -0.1f)
                horizontalLineTo(14f)
                verticalLineTo(7.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                verticalLineToRelative(8.15f)
                lineToRelative(-1.87f, -0.4f)
                curveToRelative(-0.19f, -0.03f, -1.02f, -0.15f, -1.73f, 0.56f)
                lineTo(4f, 17.22f)
                lineToRelative(5.12f, 5.19f)
                curveToRelative(0.37f, 0.38f, 0.88f, 0.59f, 1.41f, 0.59f)
                horizontalLineToRelative(6.55f)
                curveToRelative(0.98f, 0f, 1.81f, -0.7f, 1.97f, -1.67f)
                lineToRelative(0.92f, -5.44f)
                arcToRelative(2f, 2f, 0f, false, false, -1.08f, -2.12f)
                close()
                moveTo(17.08f, 21f)
                horizontalLineToRelative(-6.55f)
                lineToRelative(-3.7f, -3.78f)
                lineToRelative(4.17f, 0.89f)
                verticalLineTo(7.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(6.18f)
                horizontalLineToRelative(1.76f)
                lineTo(18f, 15.56f)
                lineTo(17.08f, 21f)
                close()
                moveTo(4.09f, 5.5f)
                horizontalLineTo(7f)
                verticalLineTo(7f)
                horizontalLineTo(2f)
                verticalLineTo(2f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(2.02f)
                curveTo(5.82f, 2.13f, 8.78f, 1f, 12f, 1f)
                curveToRelative(5.49f, 0f, 9.27f, 3.12f, 10f, 6f)
                horizontalLineToRelative(-1.57f)
                curveToRelative(-0.76f, -1.98f, -3.69f, -4.5f, -8.43f, -4.5f)
                curveToRelative(-3.03f, 0f, -5.79f, 1.14f, -7.91f, 3f)
                close()
            }
        }.build()
        return _SwipeLeft!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeLeft: ImageVector? = null
