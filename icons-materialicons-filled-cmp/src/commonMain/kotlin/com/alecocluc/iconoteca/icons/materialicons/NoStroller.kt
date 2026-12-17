package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.NoStroller: ImageVector
    get() {
        if (_NoStroller != null) {
            return _NoStroller!!
        }
        _NoStroller = ImageVector.Builder(
            name = "NoStroller",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 18f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                close()
                moveTo(18.65f, 3f)
                curveToRelative(-1.66f, 0f, -2.54f, 1.27f, -3.18f, 2.03f)
                lineToRelative(-3.5f, 4.11f)
                lineTo(17f, 14.17f)
                verticalLineToRelative(-7.9f)
                curveToRelative(0.58f, -0.68f, 0.97f, -1.27f, 1.65f, -1.27f)
                curveToRelative(0.77f, 0f, 1.35f, 0.66f, 1.35f, 1.48f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-0.52f)
                curveTo(22f, 4.56f, 20.52f, 3f, 18.65f, 3f)
                close()
                moveToRelative(-7.98f, 7.67f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineToRelative(7.97f, 7.97f)
                lineToRelative(-2.66f, 3.12f)
                curveToRelative(-0.55f, 0.65f, -0.09f, 1.65f, 0.76f, 1.65f)
                horizontalLineToRelative(6.66f)
                lineToRelative(1.17f, 1.17f)
                curveTo(14.54f, 18.42f, 14f, 19.14f, 14f, 20f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                curveToRelative(0.86f, 0f, 1.58f, -0.54f, 1.87f, -1.3f)
                lineToRelative(1.91f, 1.91f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(-4.8f, -4.8f)
                lineToRelative(-5.72f, -5.73f)
                close()
                moveToRelative(2.8f, -5.64f)
                curveToRelative(0.27f, -0.32f, 0.58f, -0.72f, 0.98f, -1.09f)
                arcToRelative(9.347f, 9.347f, 0f, false, false, -7.81f, -0.13f)
                lineToRelative(4.25f, 4.25f)
                lineToRelative(2.58f, -3.03f)
                close()
            }
        }.build()
        return _NoStroller!!
    }

@Suppress("ObjectPropertyName")
private var _NoStroller: ImageVector? = null
