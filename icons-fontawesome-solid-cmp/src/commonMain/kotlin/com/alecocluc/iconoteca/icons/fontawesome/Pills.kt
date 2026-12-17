package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Pills: ImageVector
    get() {
        if (_Pills != null) {
            return _Pills!!
        }
        _Pills = ImageVector.Builder(
            name = "Pills",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 112f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                reflectiveCurveToRelative(48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 112f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, -112f)
                close()
                moveTo(176f, 368f)
                curveToRelative(0f, -48.7f, 18.1f, -93.2f, 48f, -127f)
                lineToRelative(0f, -129f)
                curveTo(224f, 50.1f, 173.9f, 0f, 112f, 0f)
                reflectiveCurveTo(0f, 50.1f, 0f, 112f)
                lineTo(0f, 400f)
                curveToRelative(0f, 61.9f, 50.1f, 112f, 112f, 112f)
                curveToRelative(37.3f, 0f, 70.3f, -18.2f, 90.7f, -46.3f)
                curveToRelative(-17f, -28.6f, -26.7f, -62f, -26.7f, -97.7f)
                close()
                moveToRelative(64.7f, 67.4f)
                curveToRelative(4.6f, 8.7f, 16.3f, 9.7f, 23.3f, 2.7f)
                lineTo(438.1f, 264f)
                curveToRelative(7f, -7f, 6f, -18.7f, -2.7f, -23.3f)
                curveToRelative(-20.1f, -10.7f, -43f, -16.7f, -67.4f, -16.7f)
                curveToRelative(-79.5f, 0f, -144f, 64.5f, -144f, 144f)
                curveToRelative(0f, 24.3f, 6f, 47.3f, 16.7f, 67.4f)
                close()
                moveTo(297.9f, 472f)
                curveToRelative(-7f, 7f, -6f, 18.7f, 2.7f, 23.3f)
                curveToRelative(20.1f, 10.7f, 43f, 16.7f, 67.4f, 16.7f)
                curveToRelative(79.5f, 0f, 144f, -64.5f, 144f, -144f)
                curveToRelative(0f, -24.3f, -6f, -47.3f, -16.7f, -67.4f)
                curveToRelative(-4.6f, -8.7f, -16.3f, -9.7f, -23.3f, -2.7f)
                lineTo(297.9f, 472f)
                close()
            }
        }.build()
        return _Pills!!
    }

@Suppress("ObjectPropertyName")
private var _Pills: ImageVector? = null
