package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.GooglePlusSquare: ImageVector
    get() {
        if (_GooglePlusSquare != null) {
            return _GooglePlusSquare!!
        }
        _GooglePlusSquare = ImageVector.Builder(
            name = "GooglePlusSquare",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 96f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                close()
                moveTo(64f, 256f)
                curveToRelative(0f, -55.3f, 44.7f, -100f, 100f, -100f)
                curveToRelative(27f, 0f, 49.5f, 9.8f, 67f, 26.2f)
                lineToRelative(-27.1f, 26.1f)
                curveToRelative(-7.4f, -7.1f, -20.3f, -15.4f, -39.8f, -15.4f)
                curveToRelative(-34.1f, 0f, -61.9f, 28.2f, -61.9f, 63.2f)
                curveToRelative(0f, 34.9f, 27.8f, 63.2f, 61.9f, 63.2f)
                curveToRelative(39.6f, 0f, 54.4f, -28.5f, 56.8f, -43.1f)
                lineToRelative(-56.9f, 0f)
                lineToRelative(0f, -34.4f)
                lineToRelative(94.4f, 0f)
                curveToRelative(1f, 5f, 1.6f, 10.1f, 1.6f, 16.6f)
                curveToRelative(0f, 57.1f, -38.3f, 97.6f, -96f, 97.6f)
                curveToRelative(-55.3f, 0f, -100f, -44.7f, -100f, -100f)
                close()
                moveToRelative(291f, 18.2f)
                lineToRelative(0f, 29f)
                lineToRelative(-29.2f, 0f)
                lineToRelative(0f, -29f)
                lineToRelative(-29f, 0f)
                lineToRelative(0f, -29.2f)
                lineToRelative(29f, 0f)
                lineToRelative(0f, -29f)
                lineToRelative(29.2f, 0f)
                lineToRelative(0f, 29f)
                lineToRelative(29f, 0f)
                lineToRelative(0f, 29.2f)
                lineToRelative(-29f, 0f)
                close()
            }
        }.build()
        return _GooglePlusSquare!!
    }

@Suppress("ObjectPropertyName")
private var _GooglePlusSquare: ImageVector? = null
