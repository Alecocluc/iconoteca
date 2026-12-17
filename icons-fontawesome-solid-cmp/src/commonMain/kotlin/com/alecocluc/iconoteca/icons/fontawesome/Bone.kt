package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Bone: ImageVector
    get() {
        if (_Bone != null) {
            return _Bone!!
        }
        _Bone = ImageVector.Builder(
            name = "Bone",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(197.4f, 160f)
                curveToRelative(-3.9f, 0f, -7.2f, -2.8f, -8.1f, -6.6f)
                curveToRelative(-10.2f, -42.1f, -48.1f, -73.4f, -93.3f, -73.4f)
                curveToRelative(-53f, 0f, -96f, 43f, -96f, 96f)
                curveToRelative(0f, 29.1f, 12.9f, 55.1f, 33.3f, 72.7f)
                curveToRelative(4.3f, 3.7f, 4.3f, 10.8f, 0f, 14.5f)
                curveToRelative(-20.4f, 17.6f, -33.3f, 43.7f, -33.3f, 72.7f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                curveToRelative(45.2f, 0f, 83.1f, -31.3f, 93.3f, -73.4f)
                curveToRelative(0.9f, -3.8f, 4.2f, -6.6f, 8.1f, -6.6f)
                lineToRelative(245.1f, 0f)
                curveToRelative(3.9f, 0f, 7.2f, 2.8f, 8.1f, 6.6f)
                curveToRelative(10.2f, 42.1f, 48.1f, 73.4f, 93.3f, 73.4f)
                curveToRelative(53f, 0f, 96f, -43f, 96f, -96f)
                curveToRelative(0f, -29.1f, -12.9f, -55.1f, -33.3f, -72.7f)
                curveToRelative(-4.3f, -3.7f, -4.3f, -10.8f, 0f, -14.5f)
                curveToRelative(20.4f, -17.6f, 33.3f, -43.7f, 33.3f, -72.7f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                curveToRelative(-45.2f, 0f, -83.1f, 31.3f, -93.3f, 73.4f)
                curveToRelative(-0.9f, 3.8f, -4.2f, 6.6f, -8.1f, 6.6f)
                lineToRelative(-245.1f, 0f)
                close()
            }
        }.build()
        return _Bone!!
    }

@Suppress("ObjectPropertyName")
private var _Bone: ImageVector? = null
