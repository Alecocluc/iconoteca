package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Style: ImageVector
    get() {
        if (_Style != null) {
            return _Style!!
        }
        _Style = ImageVector.Builder(
            name = "Style",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(15.22f, 4.75f)
                lineTo(7.87f, 7.79f)
                lineToRelative(4.96f, 11.96f)
                lineToRelative(7.35f, -3.05f)
                lineToRelative(-4.96f, -11.95f)
                close()
                moveTo(11f, 10f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(3.87f, 11.18f)
                lineToRelative(-2.43f, 5.86f)
                curveToRelative(-0.41f, 1.02f, 0.08f, 2.19f, 1.09f, 2.61f)
                lineToRelative(1.34f, 0.56f)
                verticalLineToRelative(-9.03f)
                close()
                moveToRelative(18.16f, 4.77f)
                lineTo(17.07f, 3.98f)
                arcToRelative(2.013f, 2.013f, 0f, false, false, -1.81f, -1.23f)
                curveToRelative(-0.26f, 0f, -0.53f, 0.04f, -0.79f, 0.15f)
                lineTo(7.1f, 5.95f)
                arcToRelative(1.999f, 1.999f, 0f, false, false, -1.08f, 2.6f)
                lineToRelative(4.96f, 11.97f)
                arcToRelative(1.998f, 1.998f, 0f, false, false, 2.6f, 1.08f)
                lineToRelative(7.36f, -3.05f)
                arcToRelative(1.994f, 1.994f, 0f, false, false, 1.09f, -2.6f)
                close()
                moveToRelative(-9.2f, 3.8f)
                lineTo(7.87f, 7.79f)
                lineToRelative(7.35f, -3.04f)
                horizontalLineToRelative(0.01f)
                lineToRelative(4.95f, 11.95f)
                lineToRelative(-7.35f, 3.05f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 9f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.33f, 21.75f)
                lineToRelative(-3.45f, -8.34f)
                verticalLineToRelative(6.34f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(1.45f)
                close()
            }
        }.build()
        return _Style!!
    }

@Suppress("ObjectPropertyName")
private var _Style: ImageVector? = null
