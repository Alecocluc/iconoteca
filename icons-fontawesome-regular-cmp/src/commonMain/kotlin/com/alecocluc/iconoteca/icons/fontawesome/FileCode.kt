package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FileCode: ImageVector
    get() {
        if (_FileCode != null) {
            return _FileCode!!
        }
        _FileCode = ImageVector.Builder(
            name = "FileCode",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 48f)
                lineToRelative(112f, 0f)
                lineToRelative(0f, 88f)
                curveToRelative(0f, 39.8f, 32.2f, 72f, 72f, 72f)
                lineToRelative(88f, 0f)
                lineToRelative(0f, 240f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineTo(64f, 464f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineTo(48f, 64f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                close()
                moveTo(224f, 67.9f)
                lineToRelative(92.1f, 92.1f)
                lineToRelative(-68.1f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -68.1f)
                close()
                moveTo(64f, 0f)
                curveTo(28.7f, 0f, 0f, 28.7f, 0f, 64f)
                lineTo(0f, 448f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(256f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -261.5f)
                curveToRelative(0f, -17f, -6.7f, -33.3f, -18.7f, -45.3f)
                lineTo(242.7f, 18.7f)
                curveTo(230.7f, 6.7f, 214.5f, 0f, 197.5f, 0f)
                lineTo(64f, 0f)
                close()
                moveTo(170.2f, 295.6f)
                curveToRelative(8.6f, -10.1f, 7.5f, -25.2f, -2.6f, -33.8f)
                reflectiveCurveToRelative(-25.2f, -7.5f, -33.8f, 2.6f)
                lineToRelative(-48f, 56f)
                curveToRelative(-7.7f, 9f, -7.7f, 22.2f, 0f, 31.2f)
                lineToRelative(48f, 56f)
                curveToRelative(8.6f, 10.1f, 23.8f, 11.2f, 33.8f, 2.6f)
                reflectiveCurveToRelative(11.2f, -23.8f, 2.6f, -33.8f)
                lineToRelative(-34.6f, -40.4f)
                lineToRelative(34.6f, -40.4f)
                close()
                moveToRelative(80f, -31.2f)
                curveToRelative(-8.6f, -10.1f, -23.8f, -11.2f, -33.8f, -2.6f)
                reflectiveCurveToRelative(-11.2f, 23.8f, -2.6f, 33.8f)
                lineToRelative(34.6f, 40.4f)
                lineToRelative(-34.6f, 40.4f)
                curveToRelative(-8.6f, 10.1f, -7.5f, 25.2f, 2.6f, 33.8f)
                reflectiveCurveToRelative(25.2f, 7.5f, 33.8f, -2.6f)
                lineToRelative(48f, -56f)
                curveToRelative(7.7f, -9f, 7.7f, -22.2f, 0f, -31.2f)
                lineToRelative(-48f, -56f)
                close()
            }
        }.build()
        return _FileCode!!
    }

@Suppress("ObjectPropertyName")
private var _FileCode: ImageVector? = null
