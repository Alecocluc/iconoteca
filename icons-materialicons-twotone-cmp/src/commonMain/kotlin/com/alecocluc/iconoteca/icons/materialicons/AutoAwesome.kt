package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.AutoAwesome: ImageVector
    get() {
        if (_AutoAwesome != null) {
            return _AutoAwesome!!
        }
        _AutoAwesome = ImageVector.Builder(
            name = "AutoAwesome",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(9.99f, 11.01f)
                lineTo(9f, 8.83f)
                lineToRelative(-0.99f, 2.18f)
                lineToRelative(-2.18f, 0.99f)
                lineToRelative(2.18f, 0.99f)
                lineToRelative(0.99f, 2.18f)
                lineToRelative(0.99f, -2.18f)
                lineToRelative(2.18f, -0.99f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19f, 9f)
                lineToRelative(1.25f, -2.75f)
                lineTo(23f, 5f)
                lineToRelative(-2.75f, -1.25f)
                lineTo(19f, 1f)
                lineToRelative(-1.25f, 2.75f)
                lineTo(15f, 5f)
                lineToRelative(2.75f, 1.25f)
                close()
                moveToRelative(0f, 6f)
                lineToRelative(-1.25f, 2.75f)
                lineTo(15f, 19f)
                lineToRelative(2.75f, 1.25f)
                lineTo(19f, 23f)
                lineToRelative(1.25f, -2.75f)
                lineTo(23f, 19f)
                lineToRelative(-2.75f, -1.25f)
                close()
                moveToRelative(-7.5f, -5.5f)
                lineTo(9f, 4f)
                lineTo(6.5f, 9.5f)
                lineTo(1f, 12f)
                lineToRelative(5.5f, 2.5f)
                lineTo(9f, 20f)
                lineToRelative(2.5f, -5.5f)
                lineTo(17f, 12f)
                lineToRelative(-5.5f, -2.5f)
                close()
                moveToRelative(-1.51f, 3.49f)
                lineTo(9f, 15.17f)
                lineToRelative(-0.99f, -2.18f)
                lineTo(5.83f, 12f)
                lineToRelative(2.18f, -0.99f)
                lineTo(9f, 8.83f)
                lineToRelative(0.99f, 2.18f)
                lineToRelative(2.18f, 0.99f)
                lineToRelative(-2.18f, 0.99f)
                close()
            }
        }.build()
        return _AutoAwesome!!
    }

@Suppress("ObjectPropertyName")
private var _AutoAwesome: ImageVector? = null
