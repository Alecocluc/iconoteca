package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Star: ImageVector
    get() {
        if (_Star != null) {
            return _Star!!
        }
        _Star = ImageVector.Builder(
            name = "Star",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.38f, 98.53f)
                arcTo(11.82f, 11.82f, 0f, false, false, 225f, 90.29f)
                lineToRelative(-59.45f, -5.14f)
                arcToRelative(4f, 4f, 0f, false, true, -3.32f, -2.44f)
                lineTo(139f, 27.36f)
                horizontalLineToRelative(0f)
                arcToRelative(11.95f, 11.95f, 0f, false, false, -22.06f, 0f)
                lineTo(93.74f, 82.71f)
                arcToRelative(4f, 4f, 0f, false, true, -3.32f, 2.44f)
                lineTo(31f, 90.29f)
                arcToRelative(12f, 12f, 0f, false, false, -6.83f, 21.07f)
                lineToRelative(45.1f, 39.35f)
                arcToRelative(4f, 4f, 0f, false, true, 1.28f, 4f)
                lineTo(57f, 213.22f)
                arcToRelative(11.88f, 11.88f, 0f, false, false, 4.67f, 12.48f)
                arcToRelative(11.76f, 11.76f, 0f, false, false, 13.19f, 0.53f)
                lineToRelative(51.1f, -31f)
                arcToRelative(3.89f, 3.89f, 0f, false, true, 4.08f, 0f)
                lineToRelative(51.1f, 31f)
                arcToRelative(12f, 12f, 0f, false, false, 17.86f, -13f)
                lineToRelative(-13.52f, -58.54f)
                arcToRelative(4f, 4f, 0f, false, true, 1.28f, -4f)
                lineToRelative(45.1f, -39.35f)
                arcTo(11.89f, 11.89f, 0f, false, false, 235.38f, 98.53f)
                close()
                moveToRelative(-8.78f, 6.8f)
                lineToRelative(-45.1f, 39.35f)
                arcToRelative(12f, 12f, 0f, false, false, -3.82f, 11.8f)
                lineTo(191.2f, 215f)
                arcToRelative(4f, 4f, 0f, false, true, -1.56f, 4.2f)
                arcToRelative(3.86f, 3.86f, 0f, false, true, -4.35f, 0.17f)
                lineToRelative(-51.1f, -31f)
                arcToRelative(11.88f, 11.88f, 0f, false, false, -12.38f, 0f)
                lineToRelative(-51.1f, 31f)
                arcToRelative(3.86f, 3.86f, 0f, false, true, -4.35f, -0.17f)
                arcTo(4f, 4f, 0f, false, true, 64.8f, 215f)
                lineToRelative(13.52f, -58.54f)
                arcToRelative(12f, 12f, 0f, false, false, -3.82f, -11.8f)
                lineTo(29.4f, 105.33f)
                arcTo(4f, 4f, 0f, false, true, 28.22f, 101f)
                arcToRelative(4f, 4f, 0f, false, true, 3.44f, -2.75f)
                lineToRelative(59.45f, -5.14f)
                arcToRelative(12f, 12f, 0f, false, false, 10f, -7.31f)
                lineToRelative(23.22f, -55.36f)
                arcToRelative(4f, 4f, 0f, false, true, 7.32f, 0f)
                lineToRelative(23.22f, 55.36f)
                arcToRelative(12f, 12f, 0f, false, false, 10f, 7.31f)
                lineToRelative(59.45f, 5.14f)
                arcToRelative(4f, 4f, 0f, false, true, 3.44f, 2.75f)
                arcTo(4f, 4f, 0f, false, true, 226.6f, 105.33f)
                close()
            }
        }.build()
        return _Star!!
    }

@Suppress("ObjectPropertyName")
private var _Star: ImageVector? = null
