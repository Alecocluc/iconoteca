package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Taxi: ImageVector
    get() {
        if (_Taxi != null) {
            return _Taxi!!
        }
        _Taxi = ImageVector.Builder(
            name = "Taxi",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 32f)
                lineToRelative(-8.9f, 0f)
                curveToRelative(-42f, 0f, -79.1f, 27.3f, -91.6f, 67.4f)
                lineToRelative(-23f, 73.5f)
                curveTo(14.5f, 219.1f, 0f, 243.9f, 0f, 272f)
                lineTo(0f, 448f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -32f)
                lineToRelative(320f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -176f)
                curveToRelative(0f, -28.1f, -14.5f, -52.9f, -36.4f, -67.1f)
                lineToRelative(-23f, -73.5f)
                curveTo(440.1f, 91.3f, 402.9f, 64f, 360.9f, 64f)
                lineToRelative(-8.9f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineTo(192f, 0f)
                close()
                moveTo(151.1f, 128f)
                lineToRelative(209.9f, 0f)
                curveToRelative(14f, 0f, 26.4f, 9.1f, 30.5f, 22.5f)
                lineToRelative(13f, 41.5f)
                lineToRelative(-296.9f, 0f)
                lineToRelative(13f, -41.5f)
                curveToRelative(4.2f, -13.4f, 16.5f, -22.5f, 30.5f, -22.5f)
                close()
                moveTo(96f, 272f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
                moveToRelative(288f, 32f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
            }
        }.build()
        return _Taxi!!
    }

@Suppress("ObjectPropertyName")
private var _Taxi: ImageVector? = null
