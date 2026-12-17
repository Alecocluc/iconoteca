package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.AppleWhole: ImageVector
    get() {
        if (_AppleWhole != null) {
            return _AppleWhole!!
        }
        _AppleWhole = ImageVector.Builder(
            name = "AppleWhole",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 112f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -16f)
                curveToRelative(0f, -44.2f, 35.8f, -80f, 80f, -80f)
                lineToRelative(16f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 16f)
                curveToRelative(0f, 44.2f, -35.8f, 80f, -80f, 80f)
                lineToRelative(-16f, 0f)
                close()
                moveTo(0f, 288f)
                curveToRelative(0f, -76.3f, 35.7f, -160f, 112f, -160f)
                curveToRelative(27.3f, 0f, 59.7f, 10.3f, 82.7f, 19.3f)
                curveToRelative(18.8f, 7.3f, 39.9f, 7.3f, 58.7f, 0f)
                curveToRelative(22.9f, -8.9f, 55.4f, -19.3f, 82.7f, -19.3f)
                curveToRelative(76.3f, 0f, 112f, 83.7f, 112f, 160f)
                curveToRelative(0f, 128f, -80f, 224f, -160f, 224f)
                curveToRelative(-16.5f, 0f, -38.1f, -6.6f, -51.5f, -11.3f)
                curveToRelative(-8.1f, -2.8f, -16.9f, -2.8f, -25f, 0f)
                curveToRelative(-13.4f, 4.7f, -35f, 11.3f, -51.5f, 11.3f)
                curveToRelative(-80f, 0f, -160f, -96f, -160f, -224f)
                close()
            }
        }.build()
        return _AppleWhole!!
    }

@Suppress("ObjectPropertyName")
private var _AppleWhole: ImageVector? = null
