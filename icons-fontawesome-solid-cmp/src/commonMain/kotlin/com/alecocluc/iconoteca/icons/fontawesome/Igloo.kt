package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Igloo: ImageVector
    get() {
        if (_Igloo != null) {
            return _Igloo!!
        }
        _Igloo = ImageVector.Builder(
            name = "Igloo",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 33.8f)
                lineToRelative(0f, 126.2f)
                lineToRelative(-271.5f, 0f)
                curveToRelative(51.7f, -77.2f, 139.6f, -128f, 239.5f, -128f)
                curveToRelative(10.8f, 0f, 21.5f, 0.6f, 32f, 1.8f)
                close()
                moveTo(368f, 160f)
                lineToRelative(0f, -116.7f)
                curveToRelative(66f, 19f, 122.2f, 61f, 159.5f, 116.7f)
                lineTo(368f, 160f)
                close()
                moveTo(22.6f, 208f)
                lineToRelative(73.4f, 0f)
                lineToRelative(0f, 112f)
                lineToRelative(-96f, 0f)
                curveToRelative(0f, -39.7f, 8f, -77.6f, 22.6f, -112f)
                close()
                moveTo(176f, 320f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -112f)
                lineToRelative(288f, 0f)
                lineToRelative(0f, 112f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, 48f)
                lineToRelative(176f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineTo(48f, 480f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -64f)
                lineToRelative(176f, 0f)
                lineToRelative(0f, -48f)
                close()
                moveToRelative(304f, 0f)
                lineToRelative(0f, -112f)
                lineToRelative(73.4f, 0f)
                curveTo(568f, 242.4f, 576f, 280.3f, 576f, 320f)
                lineToRelative(-96f, 0f)
                close()
                moveTo(288f, 288f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineToRelative(0f, 80f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                close()
            }
        }.build()
        return _Igloo!!
    }

@Suppress("ObjectPropertyName")
private var _Igloo: ImageVector? = null
