package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Gun: ImageVector
    get() {
        if (_Gun != null) {
            return _Gun!!
        }
        _Gun = ImageVector.Builder(
            name = "Gun",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(528f, 56f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 8f)
                lineToRelative(-448f, 0f)
                curveTo(14.3f, 64f, 0f, 78.3f, 0f, 96f)
                lineTo(0f, 208f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(10f, 0f)
                curveToRelative(20.8f, 0f, 36.1f, 19.6f, 31f, 39.8f)
                lineTo(33f, 440.2f)
                curveToRelative(-2.4f, 9.6f, -0.2f, 19.7f, 5.8f, 27.5f)
                reflectiveCurveTo(54.1f, 480f, 64f, 480f)
                lineToRelative(96f, 0f)
                curveToRelative(14.7f, 0f, 27.5f, -10f, 31f, -24.2f)
                lineTo(217f, 352f)
                lineTo(321.4f, 352f)
                curveToRelative(23.7f, 0f, 44.8f, -14.9f, 52.7f, -37.2f)
                lineToRelative(26.7f, -74.8f)
                lineToRelative(31.1f, 0f)
                curveToRelative(8.5f, 0f, 16.6f, -3.4f, 22.6f, -9.4f)
                lineToRelative(22.6f, -22.6f)
                lineToRelative(66.7f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-16f, 0f)
                lineToRelative(0f, -8f)
                close()
                moveTo(321.4f, 304f)
                lineToRelative(-92.5f, 0f)
                lineToRelative(16f, -64f)
                lineToRelative(105f, 0f)
                lineToRelative(-21f, 58.7f)
                curveToRelative(-1.1f, 3.2f, -4.2f, 5.3f, -7.5f, 5.3f)
                close()
                moveTo(80f, 128f)
                lineToRelative(384f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                reflectiveCurveToRelative(-7.2f, 16f, -16f, 16f)
                lineTo(80f, 160f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                reflectiveCurveToRelative(7.2f, -16f, 16f, -16f)
                close()
            }
        }.build()
        return _Gun!!
    }

@Suppress("ObjectPropertyName")
private var _Gun: ImageVector? = null
