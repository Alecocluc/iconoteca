package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ShareFromSquare: ImageVector
    get() {
        if (_ShareFromSquare != null) {
            return _ShareFromSquare!!
        }
        _ShareFromSquare = ImageVector.Builder(
            name = "ShareFromSquare",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384.5f, 24f)
                lineToRelative(0f, 72f)
                lineToRelative(-64f, 0f)
                curveToRelative(-79.5f, 0f, -144f, 64.5f, -144f, 144f)
                curveToRelative(0f, 93.4f, 82.8f, 134.8f, 100.6f, 142.6f)
                curveToRelative(2.2f, 1f, 4.6f, 1.4f, 7.1f, 1.4f)
                lineToRelative(2.5f, 0f)
                curveToRelative(9.8f, 0f, 17.8f, -8f, 17.8f, -17.8f)
                curveToRelative(0f, -8.3f, -5.9f, -15.5f, -12.8f, -20.3f)
                curveToRelative(-8.9f, -6.2f, -19.2f, -18.2f, -19.2f, -40.5f)
                curveToRelative(0f, -45f, 36.5f, -81.5f, 81.5f, -81.5f)
                lineToRelative(30.5f, 0f)
                lineToRelative(0f, 72f)
                curveToRelative(0f, 9.7f, 5.8f, 18.5f, 14.8f, 22.2f)
                reflectiveCurveToRelative(19.3f, 1.7f, 26.2f, -5.2f)
                lineToRelative(136f, -136f)
                curveToRelative(9.4f, -9.4f, 9.4f, -24.6f, 0f, -33.9f)
                lineTo(425.5f, 7f)
                curveToRelative(-6.9f, -6.9f, -17.2f, -8.9f, -26.2f, -5.2f)
                reflectiveCurveTo(384.5f, 14.3f, 384.5f, 24f)
                close()
                moveToRelative(-272f, 72f)
                curveToRelative(-44.2f, 0f, -80f, 35.8f, -80f, 80f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 44.2f, 35.8f, 80f, 80f, 80f)
                lineToRelative(256f, 0f)
                curveToRelative(44.2f, 0f, 80f, -35.8f, 80f, -80f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineToRelative(-256f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(16f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-16f, 0f)
                close()
            }
        }.build()
        return _ShareFromSquare!!
    }

@Suppress("ObjectPropertyName")
private var _ShareFromSquare: ImageVector? = null
