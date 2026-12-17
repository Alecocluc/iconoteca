package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PeopleLine: ImageVector
    get() {
        if (_PeopleLine != null) {
            return _PeopleLine!!
        }
        _PeopleLine = ImageVector.Builder(
            name = "PeopleLine",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, 0f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, 128f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, -128f)
                close()
                moveToRelative(96f, 312f)
                curveToRelative(0f, 25f, -12.7f, 47f, -32f, 59.9f)
                lineToRelative(0f, 44.1f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, -44.1f)
                curveTo(204.7f, 359f, 192f, 337f, 192f, 312f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                reflectiveCurveToRelative(96f, 43f, 96f, 96f)
                lineToRelative(0f, 40f)
                close()
                moveToRelative(16f, 104f)
                lineToRelative(0f, -27.3f)
                curveToRelative(19.9f, -22.5f, 32f, -52.2f, 32f, -84.7f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -26.7f, -7.3f, -51.6f, -19.9f, -73.1f)
                curveToRelative(11.1f, -4.5f, 23.2f, -6.9f, 35.9f, -6.9f)
                curveToRelative(53f, 0f, 96f, 43f, 96f, 96f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 23.7f, -12.9f, 44.4f, -32f, 55.4f)
                lineToRelative(0f, 40.6f)
                lineToRelative(-112f, 0f)
                close()
                moveTo(64f, 375.4f)
                curveTo(44.9f, 364.4f, 32f, 343.7f, 32f, 320f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                curveToRelative(12.7f, 0f, 24.8f, 2.5f, 35.9f, 6.9f)
                curveToRelative(-12.6f, 21.4f, -19.9f, 46.4f, -19.9f, 73.1f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 32.5f, 12.1f, 62.1f, 32f, 84.7f)
                lineToRelative(0f, 27.3f)
                lineToRelative(-112f, 0f)
                lineToRelative(0f, -40.6f)
                close()
                moveTo(128f, 32f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, 112f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, -112f)
                close()
                moveToRelative(320f, 0f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, 112f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, -112f)
                close()
                moveTo(24f, 464f)
                lineToRelative(528f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineTo(24f, 512f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                close()
            }
        }.build()
        return _PeopleLine!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleLine: ImageVector? = null
