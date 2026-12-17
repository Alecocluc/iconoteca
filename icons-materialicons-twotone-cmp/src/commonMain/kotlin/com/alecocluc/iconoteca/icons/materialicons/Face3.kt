package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Face3: ImageVector
    get() {
        if (_Face3 != null) {
            return _Face3!!
        }
        _Face3 = ImageVector.Builder(
            name = "Face3",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(16.5f, 8f)
                curveToRelative(0.73f, 0f, 1.41f, -0.25f, 1.99f, -0.65f)
                curveToRelative(-1.27f, -1.77f, -3.23f, -3f, -5.49f, -3.28f)
                verticalLineToRelative(0.43f)
                curveTo(13f, 6.43f, 14.57f, 8f, 16.5f, 8f)
                close()
                moveTo(11f, 4.5f)
                verticalLineToRelative(-0.43f)
                arcToRelative(7.964f, 7.964f, 0f, false, false, -5.49f, 3.28f)
                curveToRelative(0.58f, 0.4f, 1.26f, 0.65f, 1.99f, 0.65f)
                curveTo(9.43f, 8f, 11f, 6.43f, 11f, 4.5f)
                close()
                moveTo(2.75f, 15.8f)
                lineTo(2.19f, 22f)
                horizontalLineTo(12f)
                curveToRelative(-4.18f, 0f, -7.75f, -2.56f, -9.25f, -6.2f)
                close()
                moveTo(12f, 22f)
                horizontalLineToRelative(9.81f)
                lineToRelative(-0.56f, -6.2f)
                curveTo(19.75f, 19.44f, 16.18f, 22f, 12f, 22f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.75f, 13f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.75f, 13f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.91f, 11.96f)
                curveTo(22.39f, 6.32f, 17.66f, 2f, 12f, 2f)
                reflectiveCurveTo(1.61f, 6.32f, 1.09f, 11.96f)
                lineToRelative(-0.9f, 9.86f)
                curveToRelative(-0.1f, 1.17f, 0.82f, 2.18f, 2f, 2.18f)
                horizontalLineToRelative(19.62f)
                curveToRelative(1.18f, 0f, 2.1f, -1.01f, 1.99f, -2.18f)
                lineToRelative(-0.89f, -9.86f)
                close()
                moveTo(13f, 4.07f)
                curveToRelative(2.26f, 0.28f, 4.22f, 1.51f, 5.49f, 3.28f)
                curveToRelative(-0.58f, 0.4f, -1.26f, 0.65f, -1.99f, 0.65f)
                curveTo(14.57f, 8f, 13f, 6.43f, 13f, 4.5f)
                verticalLineToRelative(-0.43f)
                close()
                moveToRelative(-2f, 0f)
                verticalLineToRelative(0.43f)
                curveTo(11f, 6.43f, 9.43f, 8f, 7.5f, 8f)
                curveToRelative(-0.73f, 0f, -1.41f, -0.25f, -1.99f, -0.65f)
                curveToRelative(1.27f, -1.77f, 3.23f, -3f, 5.49f, -3.28f)
                close()
                moveTo(4.54f, 9.13f)
                curveToRelative(0.87f, 0.55f, 1.89f, 0.87f, 2.96f, 0.87f)
                curveToRelative(1.86f, 0f, 3.5f, -0.93f, 4.5f, -2.35f)
                curveTo(13f, 9.07f, 14.64f, 10f, 16.5f, 10f)
                curveToRelative(1.07f, 0f, 2.09f, -0.32f, 2.96f, -0.87f)
                curveToRelative(0.34f, 0.89f, 0.54f, 1.86f, 0.54f, 2.87f)
                curveToRelative(0f, 4.41f, -3.59f, 8f, -8f, 8f)
                reflectiveCurveToRelative(-8f, -3.59f, -8f, -8f)
                curveToRelative(0f, -1.01f, 0.2f, -1.98f, 0.54f, -2.87f)
                close()
                moveTo(12f, 22f)
                horizontalLineTo(2.19f)
                lineToRelative(0.56f, -6.2f)
                curveTo(4.25f, 19.44f, 7.82f, 22f, 12f, 22f)
                reflectiveCurveToRelative(7.75f, -2.56f, 9.25f, -6.2f)
                lineToRelative(0.56f, 6.2f)
                horizontalLineTo(12f)
                close()
            }
        }.build()
        return _Face3!!
    }

@Suppress("ObjectPropertyName")
private var _Face3: ImageVector? = null
