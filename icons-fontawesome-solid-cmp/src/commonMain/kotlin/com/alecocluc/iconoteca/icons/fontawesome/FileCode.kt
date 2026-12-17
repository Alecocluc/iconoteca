package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FileCode: ImageVector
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
                moveTo(0f, 64f)
                curveTo(0f, 28.7f, 28.7f, 0f, 64f, 0f)
                lineTo(213.5f, 0f)
                curveToRelative(17f, 0f, 33.3f, 6.7f, 45.3f, 18.7f)
                lineTo(365.3f, 125.3f)
                curveToRelative(12f, 12f, 18.7f, 28.3f, 18.7f, 45.3f)
                lineTo(384f, 448f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 64f)
                close()
                moveToRelative(208f, -5.5f)
                lineToRelative(0f, 93.5f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineTo(325.5f, 176f)
                lineTo(208f, 58.5f)
                close()
                moveTo(154.2f, 295.6f)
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
                moveToRelative(112f, -31.2f)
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
