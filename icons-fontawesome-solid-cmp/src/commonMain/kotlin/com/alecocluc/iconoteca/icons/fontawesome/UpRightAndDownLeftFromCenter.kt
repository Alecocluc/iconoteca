package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UpRightAndDownLeftFromCenter: ImageVector
    get() {
        if (_UpRightAndDownLeftFromCenter != null) {
            return _UpRightAndDownLeftFromCenter!!
        }
        _UpRightAndDownLeftFromCenter = ImageVector.Builder(
            name = "UpRightAndDownLeftFromCenter",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(344f, 0f)
                lineTo(488f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 144f)
                curveToRelative(0f, 9.7f, -5.8f, 18.5f, -14.8f, 22.2f)
                reflectiveCurveToRelative(-19.3f, 1.7f, -26.2f, -5.2f)
                lineToRelative(-39f, -39f)
                lineToRelative(-87f, 87f)
                curveToRelative(-9.4f, 9.4f, -24.6f, 9.4f, -33.9f, 0f)
                lineToRelative(-32f, -32f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(87f, -87f)
                lineToRelative(-39f, -39f)
                curveToRelative(-6.9f, -6.9f, -8.9f, -17.2f, -5.2f, -26.2f)
                reflectiveCurveTo(334.3f, 0f, 344f, 0f)
                close()
                moveTo(168f, 512f)
                lineTo(24f, 512f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineTo(0f, 344f)
                curveToRelative(0f, -9.7f, 5.8f, -18.5f, 14.8f, -22.2f)
                reflectiveCurveTo(34.1f, 320.2f, 41f, 327f)
                lineToRelative(39f, 39f)
                lineToRelative(87f, -87f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(32f, 32f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(-87f, 87f)
                lineToRelative(39f, 39f)
                curveToRelative(6.9f, 6.9f, 8.9f, 17.2f, 5.2f, 26.2f)
                reflectiveCurveTo(177.7f, 512f, 168f, 512f)
                close()
            }
        }.build()
        return _UpRightAndDownLeftFromCenter!!
    }

@Suppress("ObjectPropertyName")
private var _UpRightAndDownLeftFromCenter: ImageVector? = null
