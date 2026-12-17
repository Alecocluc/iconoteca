package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Star: ImageVector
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
                moveTo(234.5f, 114.38f)
                lineToRelative(-45.1f, 39.36f)
                lineToRelative(13.51f, 58.6f)
                arcToRelative(16f, 16f, 0f, false, true, -23.84f, 17.34f)
                lineToRelative(-51.11f, -31f)
                lineToRelative(-51f, 31f)
                arcToRelative(16f, 16f, 0f, false, true, -23.84f, -17.34f)
                lineTo(66.61f, 153.8f)
                lineTo(21.5f, 114.38f)
                arcToRelative(16f, 16f, 0f, false, true, 9.11f, -28.06f)
                lineToRelative(59.46f, -5.15f)
                lineToRelative(23.21f, -55.36f)
                arcToRelative(15.95f, 15.95f, 0f, false, true, 29.44f, 0f)
                horizontalLineToRelative(0f)
                lineTo(166f, 81.17f)
                lineToRelative(59.44f, 5.15f)
                arcToRelative(16f, 16f, 0f, false, true, 9.11f, 28.06f)
                close()
            }
        }.build()
        return _Star!!
    }

@Suppress("ObjectPropertyName")
private var _Star: ImageVector? = null
