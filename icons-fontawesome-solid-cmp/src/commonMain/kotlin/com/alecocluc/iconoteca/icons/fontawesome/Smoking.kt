package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Smoking: ImageVector
    get() {
        if (_Smoking != null) {
            return _Smoking!!
        }
        _Smoking = ImageVector.Builder(
            name = "Smoking",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 19f)
                curveToRelative(0f, 40.3f, 16f, 79f, 44.5f, 107.5f)
                lineToRelative(21f, 21f)
                curveTo(469f, 191f, 480f, 217.4f, 480f, 245f)
                lineToRelative(0f, 19f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -19f)
                curveToRelative(0f, -14.9f, -5.9f, -29.1f, -16.4f, -39.6f)
                lineToRelative(-21f, -21f)
                curveTo(357.1f, 146.9f, 336f, 96f, 336f, 43f)
                lineToRelative(0f, -19f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                close()
                moveTo(552f, 288f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -19f)
                curveToRelative(0f, -40.3f, -16f, -79f, -44.5f, -107.5f)
                lineToRelative(-21f, -21f)
                curveTo(443f, 97f, 432f, 70.6f, 432f, 43f)
                lineToRelative(0f, -19f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 19f)
                curveToRelative(0f, 14.9f, 5.9f, 29.1f, 16.4f, 39.6f)
                lineToRelative(21f, 21f)
                curveTo(554.9f, 141.1f, 576f, 192f, 576f, 245f)
                lineToRelative(0f, 19f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                close()
                moveTo(320f, 448f)
                lineToRelative(96f, 0f)
                lineToRelative(0f, -32f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, 32f)
                close()
                moveTo(0f, 416f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(384f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineTo(64f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -32f)
                close()
                moveToRelative(576f, -40f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -112f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                close()
            }
        }.build()
        return _Smoking!!
    }

@Suppress("ObjectPropertyName")
private var _Smoking: ImageVector? = null
