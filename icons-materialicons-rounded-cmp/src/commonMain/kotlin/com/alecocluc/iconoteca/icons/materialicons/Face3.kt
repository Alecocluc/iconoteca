package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Face3: ImageVector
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
            }
        }.build()
        return _Face3!!
    }

@Suppress("ObjectPropertyName")
private var _Face3: ImageVector? = null
