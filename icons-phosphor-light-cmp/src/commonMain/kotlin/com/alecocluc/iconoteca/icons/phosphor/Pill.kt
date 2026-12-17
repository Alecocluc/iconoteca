package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Pill: ImageVector
    get() {
        if (_Pill != null) {
            return _Pill!!
        }
        _Pill = ImageVector.Builder(
            name = "Pill",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(215f, 41f)
                arcToRelative(51.28f, 51.28f, 0f, false, false, -72.5f, 0f)
                lineTo(41f, 142.5f)
                arcTo(51.26f, 51.26f, 0f, false, false, 113.49f, 215f)
                lineTo(215f, 113.5f)
                arcTo(51.31f, 51.31f, 0f, false, false, 215f, 41f)
                close()
                moveTo(105f, 206.5f)
                arcTo(39.26f, 39.26f, 0f, false, true, 49.48f, 151f)
                lineTo(96f, 104.49f)
                lineTo(151.52f, 160f)
                close()
                moveTo(206.52f, 105f)
                lineTo(160f, 151.51f)
                lineTo(104.48f, 96f)
                lineTo(151f, 49.5f)
                arcTo(39.26f, 39.26f, 0f, false, true, 206.52f, 105f)
                close()
                moveTo(188.26f, 83.76f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-24f, 24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.49f, -8.48f)
                lineToRelative(24f, -24f)
                arcTo(6f, 6f, 0f, false, true, 188.26f, 83.76f)
                close()
            }
        }.build()
        return _Pill!!
    }

@Suppress("ObjectPropertyName")
private var _Pill: ImageVector? = null
