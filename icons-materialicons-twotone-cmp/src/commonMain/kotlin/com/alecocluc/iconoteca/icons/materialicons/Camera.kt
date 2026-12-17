package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Camera: ImageVector
    get() {
        if (_Camera != null) {
            return _Camera!!
        }
        _Camera = ImageVector.Builder(
            name = "Camera",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(10.9f, 19.91f)
                curveToRelative(0.36f, 0.05f, 0.72f, 0.09f, 1.1f, 0.09f)
                arcToRelative(8f, 8f, 0f, false, false, 5.61f, -2.3f)
                lineTo(14.89f, 13f)
                lineToRelative(-3.99f, 6.91f)
                close()
                moveToRelative(-1.04f, -0.21f)
                lineToRelative(2.71f, -4.7f)
                horizontalLineTo(4.59f)
                arcToRelative(8.033f, 8.033f, 0f, false, false, 5.27f, 4.7f)
                close()
                moveTo(8.54f, 12f)
                lineTo(5.7f, 7.09f)
                arcTo(7.96f, 7.96f, 0f, false, false, 4f, 12f)
                curveToRelative(0f, 0.69f, 0.1f, 1.36f, 0.26f, 2f)
                horizontalLineToRelative(5.43f)
                lineToRelative(-1.15f, -2f)
                close()
                moveToRelative(9.76f, 4.91f)
                arcTo(7.96f, 7.96f, 0f, false, false, 20f, 12f)
                curveToRelative(0f, -0.69f, -0.1f, -1.36f, -0.26f, -2f)
                horizontalLineToRelative(-5.43f)
                lineToRelative(3.99f, 6.91f)
                close()
                moveTo(13.73f, 9f)
                horizontalLineToRelative(5.68f)
                arcToRelative(8.025f, 8.025f, 0f, false, false, -5.28f, -4.7f)
                lineTo(11.42f, 9f)
                horizontalLineToRelative(2.31f)
                close()
                moveToRelative(-3.46f, 0f)
                lineToRelative(2.83f, -4.92f)
                curveTo(12.74f, 4.03f, 12.37f, 4f, 12f, 4f)
                curveToRelative(-2.18f, 0f, -4.16f, 0.88f, -5.6f, 2.3f)
                lineTo(9.12f, 11f)
                lineToRelative(1.15f, -2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 22f)
                curveToRelative(5.52f, 0f, 10f, -4.48f, 10f, -10f)
                curveToRelative(0f, -4.75f, -3.31f, -8.72f, -7.75f, -9.74f)
                lineToRelative(-0.08f, -0.04f)
                lineToRelative(-0.01f, 0.02f)
                curveTo(13.46f, 2.09f, 12.74f, 2f, 12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                close()
                moveToRelative(0f, -2f)
                curveToRelative(-0.38f, 0f, -0.74f, -0.04f, -1.1f, -0.09f)
                lineTo(14.89f, 13f)
                lineToRelative(2.72f, 4.7f)
                arcTo(8f, 8f, 0f, false, true, 12f, 20f)
                close()
                moveToRelative(8f, -8f)
                curveToRelative(0f, 1.85f, -0.64f, 3.55f, -1.7f, 4.91f)
                lineToRelative(-4f, -6.91f)
                horizontalLineToRelative(5.43f)
                curveToRelative(0.17f, 0.64f, 0.27f, 1.31f, 0.27f, 2f)
                close()
                moveToRelative(-0.59f, -3f)
                horizontalLineToRelative(-7.99f)
                lineToRelative(2.71f, -4.7f)
                curveToRelative(2.4f, 0.66f, 4.35f, 2.42f, 5.28f, 4.7f)
                close()
                moveTo(12f, 4f)
                curveToRelative(0.37f, 0f, 0.74f, 0.03f, 1.1f, 0.08f)
                lineTo(10.27f, 9f)
                lineToRelative(-1.15f, 2f)
                lineTo(6.4f, 6.3f)
                arcTo(7.958f, 7.958f, 0f, false, true, 12f, 4f)
                close()
                moveToRelative(-8f, 8f)
                curveToRelative(0f, -1.85f, 0.64f, -3.55f, 1.7f, -4.91f)
                lineTo(8.54f, 12f)
                lineToRelative(1.15f, 2f)
                horizontalLineTo(4.26f)
                curveTo(4.1f, 13.36f, 4f, 12.69f, 4f, 12f)
                close()
                moveToRelative(6.27f, 3f)
                horizontalLineToRelative(2.3f)
                lineToRelative(-2.71f, 4.7f)
                arcTo(8.05f, 8.05f, 0f, false, true, 4.58f, 15f)
                horizontalLineToRelative(5.69f)
                close()
            }
        }.build()
        return _Camera!!
    }

@Suppress("ObjectPropertyName")
private var _Camera: ImageVector? = null
