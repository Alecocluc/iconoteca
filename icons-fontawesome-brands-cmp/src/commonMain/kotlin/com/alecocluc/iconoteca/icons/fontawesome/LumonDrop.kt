package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.LumonDrop: ImageVector
    get() {
        if (_LumonDrop != null) {
            return _LumonDrop!!
        }
        _LumonDrop = ImageVector.Builder(
            name = "LumonDrop",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 32f)
                curveToRelative(53f, 0f, 96f, 43f, 96f, 96f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 53f, -43f, 96f, -96f, 96f)
                lineTo(96f, 448f)
                curveToRelative(-53f, 0f, -96f, -43f, -96f, -96f)
                lineTo(0f, 128f)
                curveTo(0f, 75f, 43f, 32f, 96f, 32f)
                lineToRelative(384f, 0f)
                close()
                moveTo(302.4f, 114.7f)
                curveToRelative(-9.8f, -16.4f, -20.5f, -16.4f, -29.6f, 0f)
                lineToRelative(-68.9f, 114f)
                curveToRelative(-10.7f, 15.6f, -16.4f, 32.8f, -16.4f, 52.5f)
                curveToRelative(0f, 50.9f, 44.3f, 94.3f, 100.1f, 94.3f)
                curveToRelative(55f, 0f, 100.9f, -43.5f, 100.9f, -94.3f)
                curveToRelative(0f, -19.7f, -6.6f, -37.8f, -17.2f, -52.5f)
                lineToRelative(-68.9f, -114f)
                close()
            }
        }.build()
        return _LumonDrop!!
    }

@Suppress("ObjectPropertyName")
private var _LumonDrop: ImageVector? = null
