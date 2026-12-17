package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FileCircleQuestion: ImageVector
    get() {
        if (_FileCircleQuestion != null) {
            return _FileCircleQuestion!!
        }
        _FileCircleQuestion = ImageVector.Builder(
            name = "FileCircleQuestion",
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
                lineToRelative(180f, 0f)
                curveToRelative(-22.7f, -31.5f, -36f, -70.2f, -36f, -112f)
                curveToRelative(0f, -100.6f, 77.4f, -183.2f, 176f, -191.3f)
                lineToRelative(0f, -38.1f)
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
                moveTo(432f, 544f)
                arcToRelative(144f, 144f, 0f, true, false, 0f, -288f)
                arcToRelative(144f, 144f, 0f, true, false, 0f, 288f)
                close()
                moveToRelative(0f, -100f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, 40f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, -40f)
                close()
                moveToRelative(0f, -100f)
                curveToRelative(-11.6f, 0f, -21.3f, 8.2f, -23.5f, 19.2f)
                curveToRelative(-1.8f, 8.7f, -10.2f, 14.3f, -18.9f, 12.5f)
                reflectiveCurveToRelative(-14.3f, -10.2f, -12.5f, -18.9f)
                curveToRelative(5.2f, -25.6f, 27.8f, -44.8f, 54.9f, -44.8f)
                curveToRelative(30.9f, 0f, 56f, 25.1f, 56f, 56f)
                curveToRelative(0f, 19.8f, -11.7f, 37.8f, -29.8f, 45.9f)
                lineToRelative(-10.4f, 4.6f)
                curveToRelative(-1.2f, 7.7f, -7.8f, 13.5f, -15.8f, 13.5f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                curveToRelative(0f, -11.2f, 6.6f, -21.3f, 16.8f, -25.9f)
                lineToRelative(12.4f, -5.5f)
                curveToRelative(6.6f, -2.9f, 10.8f, -9.4f, 10.8f, -16.6f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                close()
            }
        }.build()
        return _FileCircleQuestion!!
    }

@Suppress("ObjectPropertyName")
private var _FileCircleQuestion: ImageVector? = null
