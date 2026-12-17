package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Mosque: ImageVector
    get() {
        if (_Mosque != null) {
            return _Mosque!!
        }
        _Mosque = ImageVector.Builder(
            name = "Mosque",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(174.8f, 224f)
                lineToRelative(226.4f, 0f)
                curveToRelative(43.5f, 0f, 78.8f, -35.3f, 78.8f, -78.8f)
                curveToRelative(0f, -25.5f, -12.3f, -49.4f, -33.1f, -64.2f)
                lineTo(297.3f, -25.4f)
                curveToRelative(-5.6f, -3.9f, -13f, -3.9f, -18.5f, 0f)
                lineTo(129.1f, 81f)
                curveTo(108.3f, 95.8f, 96f, 119.7f, 96f, 145.2f)
                curveTo(96f, 188.7f, 131.3f, 224f, 174.8f, 224f)
                close()
                moveTo(512f, 512f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -224f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 48f)
                lineToRelative(-448f, 0f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveTo(0f, 206.3f, 0f, 224f)
                lineTo(0f, 448f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(448f, 0f)
                close()
                moveTo(240f, 384f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                reflectiveCurveToRelative(48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 80f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, -80f)
                close()
            }
        }.build()
        return _Mosque!!
    }

@Suppress("ObjectPropertyName")
private var _Mosque: ImageVector? = null
