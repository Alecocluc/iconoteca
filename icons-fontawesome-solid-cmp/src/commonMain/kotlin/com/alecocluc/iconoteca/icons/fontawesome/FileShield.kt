package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FileShield: ImageVector
    get() {
        if (_FileShield != null) {
            return _FileShield!!
        }
        _FileShield = ImageVector.Builder(
            name = "FileShield",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 0f)
                curveTo(60.7f, 0f, 32f, 28.7f, 32f, 64f)
                lineToRelative(0f, 384f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(201.2f, 0f)
                curveTo(261f, 469.4f, 240f, 414.5f, 240f, 356.4f)
                lineToRelative(0f, -31.1f)
                curveToRelative(0f, -34.4f, 22f, -65f, 54.7f, -75.9f)
                lineToRelative(112f, -37.3f)
                curveToRelative(3.1f, -1f, 6.2f, -1.8f, 9.3f, -2.5f)
                lineToRelative(0f, -39.1f)
                curveToRelative(0f, -17f, -6.7f, -33.3f, -18.7f, -45.3f)
                lineTo(290.7f, 18.7f)
                curveTo(278.7f, 6.7f, 262.5f, 0f, 245.5f, 0f)
                lineTo(96f, 0f)
                close()
                moveTo(357.5f, 176f)
                lineTo(264f, 176f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineTo(240f, 58.5f)
                lineTo(357.5f, 176f)
                close()
                moveToRelative(87.8f, 312.5f)
                lineToRelative(-13.3f, 6.3f)
                lineToRelative(0f, -188.1f)
                lineToRelative(96f, 32f)
                lineToRelative(0f, 19.6f)
                curveToRelative(0f, 55.8f, -32.2f, 106.5f, -82.7f, 130.3f)
                close()
                moveTo(421.9f, 259.5f)
                lineToRelative(-112f, 37.3f)
                curveToRelative(-13.1f, 4.4f, -21.9f, 16.6f, -21.9f, 30.4f)
                lineToRelative(0f, 31.1f)
                curveToRelative(0f, 74.4f, 43f, 142.1f, 110.2f, 173.7f)
                lineToRelative(18.5f, 8.7f)
                curveToRelative(4.8f, 2.2f, 10f, 3.4f, 15.2f, 3.4f)
                reflectiveCurveToRelative(10.5f, -1.2f, 15.2f, -3.4f)
                lineToRelative(18.5f, -8.7f)
                curveTo(533f, 500.3f, 576f, 432.6f, 576f, 358.2f)
                lineToRelative(0f, -31.1f)
                curveToRelative(0f, -13.8f, -8.8f, -26f, -21.9f, -30.4f)
                lineToRelative(-112f, -37.3f)
                curveToRelative(-6.6f, -2.2f, -13.7f, -2.2f, -20.2f, 0f)
                close()
            }
        }.build()
        return _FileShield!!
    }

@Suppress("ObjectPropertyName")
private var _FileShield: ImageVector? = null
