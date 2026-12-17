package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CirclesFour: ImageVector
    get() {
        if (_CirclesFour != null) {
            return _CirclesFour!!
        }
        _CirclesFour = ImageVector.Builder(
            name = "CirclesFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 44f)
                arcToRelative(36f, 36f, 0f, true, false, 36f, 36f)
                arcTo(36f, 36f, 0f, false, false, 80f, 44f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 80f, 108f)
                close()
                moveToRelative(96f, 8f)
                arcToRelative(36f, 36f, 0f, true, false, -36f, -36f)
                arcTo(36f, 36f, 0f, false, false, 176f, 116f)
                close()
                moveToRelative(0f, -64f)
                arcToRelative(28f, 28f, 0f, true, true, -28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 176f, 52f)
                close()
                moveTo(80f, 140f)
                arcToRelative(36f, 36f, 0f, true, false, 36f, 36f)
                arcTo(36f, 36f, 0f, false, false, 80f, 140f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 80f, 204f)
                close()
                moveToRelative(96f, -64f)
                arcToRelative(36f, 36f, 0f, true, false, 36f, 36f)
                arcTo(36f, 36f, 0f, false, false, 176f, 140f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 176f, 204f)
                close()
            }
        }.build()
        return _CirclesFour!!
    }

@Suppress("ObjectPropertyName")
private var _CirclesFour: ImageVector? = null
