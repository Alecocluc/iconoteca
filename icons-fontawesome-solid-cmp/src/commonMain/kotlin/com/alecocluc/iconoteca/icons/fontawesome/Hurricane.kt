package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Hurricane: ImageVector
    get() {
        if (_Hurricane != null) {
            return _Hurricane!!
        }
        _Hurricane = ImageVector.Builder(
            name = "Hurricane",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 208f)
                curveTo(0f, 104.4f, 75.7f, 18.5f, 174.9f, 2.6f)
                curveTo(184f, 1.2f, 192f, 8.6f, 192f, 17.9f)
                lineToRelative(0f, 63.3f)
                curveToRelative(0f, 8.4f, 6.5f, 15.3f, 14.7f, 16.5f)
                curveToRelative(100.3f, 14.9f, 177.3f, 101.3f, 177.3f, 205.7f)
                curveToRelative(0f, 103.6f, -75.7f, 189.5f, -174.9f, 205.4f)
                curveToRelative(-9.2f, 1.5f, -17.1f, -5.9f, -17.1f, -15.2f)
                lineToRelative(0f, -63.3f)
                curveTo(192f, 421.9f, 185.5f, 415f, 177.3f, 413.7f)
                curveTo(77f, 398.9f, 0f, 312.4f, 0f, 208f)
                close()
                moveToRelative(288f, 48f)
                arcToRelative(96f, 96f, 0f, true, false, -192f, 0f)
                arcToRelative(96f, 96f, 0f, true, false, 192f, 0f)
                close()
                moveToRelative(-96f, -32f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
            }
        }.build()
        return _Hurricane!!
    }

@Suppress("ObjectPropertyName")
private var _Hurricane: ImageVector? = null
