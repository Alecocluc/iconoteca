package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.User: ImageVector
    get() {
        if (_User != null) {
            return _User!!
        }
        _User = ImageVector.Builder(
            name = "User",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 96f)
                arcToRelative(64f, 64f, 0f, true, true, -64f, -64f)
                arcTo(64f, 64f, 0f, false, true, 192f, 96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.92f, 212f)
                curveToRelative(-15.23f, -26.33f, -38.7f, -45.21f, -66.09f, -54.16f)
                arcToRelative(72f, 72f, 0f, true, false, -73.66f, 0f)
                curveTo(63.78f, 166.78f, 40.31f, 185.66f, 25.08f, 212f)
                arcToRelative(8f, 8f, 0f, true, false, 13.85f, 8f)
                curveToRelative(18.84f, -32.56f, 52.14f, -52f, 89.07f, -52f)
                reflectiveCurveToRelative(70.23f, 19.44f, 89.07f, 52f)
                arcToRelative(8f, 8f, 0f, true, false, 13.85f, -8f)
                close()
                moveTo(72f, 96f)
                arcToRelative(56f, 56f, 0f, true, true, 56f, 56f)
                arcTo(56.06f, 56.06f, 0f, false, true, 72f, 96f)
                close()
            }
        }.build()
        return _User!!
    }

@Suppress("ObjectPropertyName")
private var _User: ImageVector? = null
