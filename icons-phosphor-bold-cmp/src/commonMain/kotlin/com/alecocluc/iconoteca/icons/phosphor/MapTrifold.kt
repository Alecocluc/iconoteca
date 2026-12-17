package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MapTrifold: ImageVector
    get() {
        if (_MapTrifold != null) {
            return _MapTrifold!!
        }
        _MapTrifold = ImageVector.Builder(
            name = "MapTrifold",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(231.38f, 46.54f)
                arcToRelative(12f, 12f, 0f, false, false, -10.29f, -2.18f)
                lineTo(161.4f, 59.28f)
                lineToRelative(-60f, -30f)
                arcToRelative(12f, 12f, 0f, false, false, -8.28f, -0.91f)
                lineToRelative(-64f, 16f)
                arcTo(12f, 12f, 0f, false, false, 20f, 56f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 14.91f, 11.64f)
                lineTo(94.6f, 196.72f)
                lineToRelative(60f, 30f)
                arcToRelative(12f, 12f, 0f, false, false, 8.28f, 0.91f)
                lineToRelative(64f, -16f)
                arcTo(12f, 12f, 0f, false, false, 236f, 200f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 231.38f, 46.54f)
                close()
                moveTo(108f, 59.42f)
                lineToRelative(40f, 20f)
                verticalLineTo(196.58f)
                lineToRelative(-40f, -20f)
                close()
                moveToRelative(-64f, 6f)
                lineToRelative(40f, -10f)
                verticalLineTo(174.63f)
                lineToRelative(-40f, 10f)
                close()
                moveTo(212f, 190.63f)
                lineToRelative(-40f, 10f)
                verticalLineTo(81.37f)
                lineToRelative(40f, -10f)
                close()
            }
        }.build()
        return _MapTrifold!!
    }

@Suppress("ObjectPropertyName")
private var _MapTrifold: ImageVector? = null
