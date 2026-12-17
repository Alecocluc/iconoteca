package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Windows: ImageVector
    get() {
        if (_Windows != null) {
            return _Windows!!
        }
        _Windows = ImageVector.Builder(
            name = "Windows",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 93.7f)
                lineToRelative(183.6f, -25.3f)
                lineToRelative(0f, 177.4f)
                lineToRelative(-183.6f, 0f)
                lineToRelative(0f, -152.1f)
                close()
                moveTo(0f, 418.3f)
                lineToRelative(183.6f, 25.3f)
                lineToRelative(0f, -175.2f)
                lineToRelative(-183.6f, 0f)
                lineToRelative(0f, 149.9f)
                close()
                moveToRelative(203.8f, 28f)
                lineToRelative(244.2f, 33.7f)
                lineToRelative(0f, -211.6f)
                lineToRelative(-244.2f, 0f)
                lineToRelative(0f, 177.9f)
                close()
                moveToRelative(0f, -380.6f)
                lineToRelative(0f, 180.1f)
                lineToRelative(244.2f, 0f)
                lineToRelative(0f, -213.8f)
                lineToRelative(-244.2f, 33.7f)
                close()
            }
        }.build()
        return _Windows!!
    }

@Suppress("ObjectPropertyName")
private var _Windows: ImageVector? = null
