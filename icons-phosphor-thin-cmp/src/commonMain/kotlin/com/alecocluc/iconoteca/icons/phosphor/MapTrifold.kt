package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MapTrifold: ImageVector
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
                moveTo(226.46f, 52.85f)
                arcToRelative(4f, 4f, 0f, false, false, -3.43f, -0.73f)
                lineTo(160.47f, 67.76f)
                lineTo(97.79f, 36.42f)
                arcToRelative(4f, 4f, 0f, false, false, -2.76f, -0.3f)
                lineToRelative(-64f, 16f)
                arcTo(4f, 4f, 0f, false, false, 28f, 56f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 5f, 3.88f)
                lineToRelative(62.56f, -15.64f)
                lineToRelative(62.68f, 31.34f)
                arcToRelative(4f, 4f, 0f, false, false, 2.76f, 0.3f)
                lineToRelative(64f, -16f)
                arcToRelative(4f, 4f, 0f, false, false, 3f, -3.88f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, false, 226.46f, 52.85f)
                close()
                moveTo(100f, 46.47f)
                lineToRelative(56f, 28f)
                verticalLineTo(209.53f)
                lineToRelative(-56f, -28f)
                close()
                moveTo(36f, 59.12f)
                lineToRelative(56f, -14f)
                verticalLineTo(180.88f)
                lineToRelative(-56f, 14f)
                close()
                moveTo(220f, 196.88f)
                lineToRelative(-56f, 14f)
                verticalLineTo(75.12f)
                lineToRelative(56f, -14f)
                close()
            }
        }.build()
        return _MapTrifold!!
    }

@Suppress("ObjectPropertyName")
private var _MapTrifold: ImageVector? = null
