package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.StarFour: ImageVector
    get() {
        if (_StarFour != null) {
            return _StarFour!!
        }
        _StarFour = ImageVector.Builder(
            name = "StarFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.86f, 109.25f)
                lineTo(169.18f, 86.82f)
                lineTo(146.75f, 25.14f)
                arcToRelative(19.95f, 19.95f, 0f, false, false, -37.5f, 0f)
                lineTo(86.82f, 86.82f)
                lineTo(25.14f, 109.25f)
                arcToRelative(19.95f, 19.95f, 0f, false, false, 0f, 37.5f)
                lineToRelative(61.68f, 22.43f)
                lineToRelative(22.43f, 61.68f)
                arcToRelative(19.95f, 19.95f, 0f, false, false, 37.5f, 0f)
                lineToRelative(22.43f, -61.68f)
                lineToRelative(61.68f, -22.43f)
                arcToRelative(19.95f, 19.95f, 0f, false, false, 0f, -37.5f)
                close()
                moveToRelative(-71.65f, 38f)
                arcToRelative(19.92f, 19.92f, 0f, false, false, -11.94f, 11.94f)
                lineToRelative(-19.27f, 53f)
                lineToRelative(-19.27f, -53f)
                arcToRelative(19.92f, 19.92f, 0f, false, false, -11.94f, -11.94f)
                lineTo(43.79f, 128f)
                lineToRelative(53f, -19.27f)
                arcToRelative(19.92f, 19.92f, 0f, false, false, 11.94f, -11.94f)
                lineToRelative(19.27f, -53f)
                lineToRelative(19.27f, 53f)
                arcToRelative(19.92f, 19.92f, 0f, false, false, 11.94f, 11.94f)
                lineToRelative(53f, 19.27f)
                close()
            }
        }.build()
        return _StarFour!!
    }

@Suppress("ObjectPropertyName")
private var _StarFour: ImageVector? = null
