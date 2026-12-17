package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Icecream: ImageVector
    get() {
        if (_Icecream != null) {
            return _Icecream!!
        }
        _Icecream = ImageVector.Builder(
            name = "Icecream",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(9.32f, 13.42f)
                lineToRelative(2.73f, 5.21f)
                lineToRelative(2.67f, -5.23f)
                arcToRelative(6.468f, 6.468f, 0f, false, true, -5.4f, 0.02f)
                close()
                moveToRelative(7.99f, -5.4f)
                lineToRelative(-0.77f, -0.12f)
                lineToRelative(-0.06f, -0.78f)
                curveTo(16.29f, 4.8f, 14.34f, 3f, 12f, 3f)
                reflectiveCurveTo(7.71f, 4.8f, 7.51f, 7.12f)
                lineToRelative(-0.06f, 0.78f)
                lineToRelative(-0.77f, 0.13f)
                arcTo(1.999f, 1.999f, 0f, false, false, 7f, 12f)
                curveToRelative(0.52f, 0f, 1.01f, -0.21f, 1.39f, -0.56f)
                lineToRelative(0.56f, -0.54f)
                lineToRelative(0.66f, 0.41f)
                arcToRelative(4.52f, 4.52f, 0f, false, false, 4.78f, 0.01f)
                lineToRelative(0.66f, -0.42f)
                lineToRelative(0.56f, 0.54f)
                curveToRelative(0.38f, 0.36f, 0.87f, 0.56f, 1.39f, 0.56f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                curveToRelative(0f, -0.99f, -0.72f, -1.82f, -1.69f, -1.98f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.38f, 6.24f)
                curveTo(17.79f, 3.24f, 15.14f, 1f, 12f, 1f)
                reflectiveCurveTo(6.21f, 3.24f, 5.62f, 6.24f)
                arcTo(4.014f, 4.014f, 0f, false, false, 3f, 10f)
                curveToRelative(0f, 2.21f, 1.79f, 4f, 4f, 4f)
                curveToRelative(0.12f, 0f, 0.23f, -0.02f, 0.34f, -0.02f)
                lineTo(12.07f, 23f)
                lineToRelative(4.61f, -9.03f)
                curveToRelative(0.11f, 0.01f, 0.21f, 0.03f, 0.32f, 0.03f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                curveToRelative(0f, -1.71f, -1.08f, -3.19f, -2.62f, -3.76f)
                close()
                moveToRelative(-6.33f, 12.39f)
                lineToRelative(-2.73f, -5.21f)
                arcToRelative(6.468f, 6.468f, 0f, false, false, 5.4f, -0.02f)
                lineToRelative(-2.67f, 5.23f)
                close()
                moveTo(17f, 12f)
                curveToRelative(-0.52f, 0f, -1.01f, -0.2f, -1.39f, -0.56f)
                lineToRelative(-0.56f, -0.54f)
                lineToRelative(-0.66f, 0.42f)
                arcToRelative(4.52f, 4.52f, 0f, false, true, -4.78f, -0.01f)
                lineToRelative(-0.66f, -0.41f)
                lineToRelative(-0.56f, 0.54f)
                curveToRelative(-0.38f, 0.35f, -0.87f, 0.56f, -1.39f, 0.56f)
                arcToRelative(1.999f, 1.999f, 0f, false, true, -0.32f, -3.97f)
                lineToRelative(0.77f, -0.13f)
                lineToRelative(0.06f, -0.78f)
                curveTo(7.71f, 4.8f, 9.66f, 3f, 12f, 3f)
                reflectiveCurveToRelative(4.29f, 1.8f, 4.48f, 4.12f)
                lineToRelative(0.06f, 0.78f)
                lineToRelative(0.77f, 0.12f)
                curveToRelative(0.97f, 0.16f, 1.69f, 0.99f, 1.69f, 1.98f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                close()
            }
        }.build()
        return _Icecream!!
    }

@Suppress("ObjectPropertyName")
private var _Icecream: ImageVector? = null
