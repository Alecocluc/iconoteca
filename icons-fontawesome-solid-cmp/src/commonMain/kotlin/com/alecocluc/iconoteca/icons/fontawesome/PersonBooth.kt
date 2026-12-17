package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PersonBooth: ImageVector
    get() {
        if (_PersonBooth != null) {
            return _PersonBooth!!
        }
        _PersonBooth = ImageVector.Builder(
            name = "PersonBooth",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 24f)
                arcTo(56f, 56f, 0f, true, true, 152f, 24f)
                arcTo(56f, 56f, 0f, true, true, 40f, 24f)
                close()
                moveToRelative(51.1f, 88f)
                curveToRelative(23.5f, 0f, 45.5f, 11.3f, 59.1f, 30.4f)
                lineToRelative(48.7f, 68.2f)
                curveToRelative(6f, 8.4f, 15.7f, 13.4f, 26f, 13.4f)
                lineToRelative(31.1f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-31.1f, 0f)
                curveToRelative(-31f, 0f, -60.1f, -15f, -78.1f, -40.2f)
                lineToRelative(-2.8f, -3.9f)
                lineToRelative(0f, 80.1f)
                lineToRelative(41.6f, 31.2f)
                curveTo(209.8f, 373.3f, 224f, 401.8f, 224f, 432f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -10.1f, -4.7f, -19.6f, -12.8f, -25.6f)
                lineTo(70.4f, 348.8f)
                curveTo(46.2f, 330.7f, 32f, 302.2f, 32f, 272f)
                lineToRelative(0f, -100.9f)
                curveTo(32f, 138.5f, 58.5f, 112f, 91.1f, 112f)
                close()
                moveTo(32f, 512f)
                lineToRelative(0f, -132.7f)
                curveToRelative(3.1f, 2.7f, 6.3f, 5.4f, 9.6f, 7.9f)
                lineTo(96f, 428f)
                lineTo(96f, 512f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                close()
                moveToRelative(544f, -88f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -72f)
                lineToRelative(-168f, 0f)
                curveToRelative(-7.1f, 0f, -13.8f, -3.1f, -18.4f, -8.6f)
                reflectiveCurveToRelative(-6.5f, -12.6f, -5.3f, -19.6f)
                lineToRelative(30.7f, -176.7f)
                lineToRelative(-63.1f, -137.6f)
                lineToRelative(0f, 72f)
                curveToRelative(-5.2f, -1f, -10.5f, -1.6f, -16f, -1.6f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -120f)
                curveToRelative(0f, -30.9f, 25.1f, -56f, 56f, -56f)
                lineTo(520f, 0f)
                curveToRelative(30.9f, 0f, 56f, 25.1f, 56f, 56f)
                lineToRelative(0f, 368f)
                close()
                moveTo(288f, 336f)
                curveToRelative(5.5f, 0f, 10.8f, -0.6f, 16f, -1.6f)
                lineTo(304f, 520f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -184f)
                lineToRelative(32f, 0f)
                close()
            }
        }.build()
        return _PersonBooth!!
    }

@Suppress("ObjectPropertyName")
private var _PersonBooth: ImageVector? = null
