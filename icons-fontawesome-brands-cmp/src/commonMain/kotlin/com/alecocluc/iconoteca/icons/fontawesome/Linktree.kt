package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Linktree: ImageVector
    get() {
        if (_Linktree != null) {
            return _Linktree!!
        }
        _Linktree = ImageVector.Builder(
            name = "Linktree",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 173.4f)
                lineToRelative(125.8f, 0f)
                lineToRelative(-89.4f, -85.4f)
                lineToRelative(49.5f, -51f)
                lineToRelative(85.2f, 87.8f)
                lineToRelative(0f, -124.8f)
                lineToRelative(73.9f, 0f)
                lineToRelative(0f, 124.8f)
                lineToRelative(85.2f, -87.6f)
                lineToRelative(49.4f, 50.8f)
                lineToRelative(-89.4f, 85.2f)
                lineToRelative(125.7f, 0f)
                lineToRelative(0f, 70.5f)
                lineToRelative(-126.4f, 0f)
                lineToRelative(90f, 87.6f)
                lineToRelative(-49.3f, 49.8f)
                lineToRelative(-122.2f, -123f)
                lineToRelative(-122.2f, 123f)
                lineToRelative(-49.5f, -49.6f)
                lineToRelative(90f, -87.6f)
                lineToRelative(-126.4f, 0f)
                lineToRelative(0f, -70.5f)
                close()
                moveTo(186.9f, 344.8f)
                lineToRelative(73.9f, 0f)
                lineToRelative(0f, 167.2f)
                lineToRelative(-73.9f, 0f)
                lineToRelative(0f, -167.2f)
                close()
            }
        }.build()
        return _Linktree!!
    }

@Suppress("ObjectPropertyName")
private var _Linktree: ImageVector? = null
