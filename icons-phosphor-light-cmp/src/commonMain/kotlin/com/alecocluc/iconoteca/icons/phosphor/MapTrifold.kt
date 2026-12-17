package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MapTrifold: ImageVector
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
                moveTo(227.69f, 51.27f)
                arcToRelative(6f, 6f, 0f, false, false, -5.15f, -1.09f)
                lineTo(160.7f, 65.64f)
                lineToRelative(-62f, -31f)
                arcToRelative(6f, 6f, 0f, false, false, -4.14f, -0.45f)
                lineToRelative(-64f, 16f)
                arcTo(6f, 6f, 0f, false, false, 26f, 56f)
                verticalLineTo(200f)
                arcToRelative(6f, 6f, 0f, false, false, 7.46f, 5.82f)
                lineTo(95.3f, 190.36f)
                lineToRelative(62f, 31f)
                arcToRelative(6f, 6f, 0f, false, false, 4.14f, 0.45f)
                lineToRelative(64f, -16f)
                arcTo(6f, 6f, 0f, false, false, 230f, 200f)
                verticalLineTo(56f)
                arcTo(6f, 6f, 0f, false, false, 227.69f, 51.27f)
                close()
                moveTo(102f, 49.71f)
                lineToRelative(52f, 26f)
                verticalLineTo(206.29f)
                lineToRelative(-52f, -26f)
                close()
                moveToRelative(-64f, 11f)
                lineToRelative(52f, -13f)
                verticalLineTo(179.32f)
                lineToRelative(-52f, 13f)
                close()
                moveTo(218f, 195.32f)
                lineToRelative(-52f, 13f)
                verticalLineTo(76.68f)
                lineToRelative(52f, -13f)
                close()
            }
        }.build()
        return _MapTrifold!!
    }

@Suppress("ObjectPropertyName")
private var _MapTrifold: ImageVector? = null
