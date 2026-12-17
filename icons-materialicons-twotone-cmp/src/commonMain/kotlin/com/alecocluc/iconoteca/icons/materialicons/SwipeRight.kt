package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SwipeRight: ImageVector
    get() {
        if (_SwipeRight != null) {
            return _SwipeRight!!
        }
        _SwipeRight = ImageVector.Builder(
            name = "SwipeRight",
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
                moveTo(12f, 2.5f)
                curveTo(7.26f, 2.5f, 4.33f, 5.02f, 3.57f, 7f)
                horizontalLineTo(2f)
                curveToRelative(0.73f, -2.88f, 4.51f, -6f, 10f, -6f)
                curveToRelative(3.22f, 0f, 6.18f, 1.13f, 8.5f, 3.02f)
                verticalLineTo(2f)
                horizontalLineTo(22f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-5f)
                verticalLineTo(5.5f)
                horizontalLineToRelative(2.91f)
                curveToRelative(-2.12f, -1.86f, -4.88f, -3f, -7.91f, -3f)
                close()
            }
        }.build()
        return _SwipeRight!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeRight: ImageVector? = null
