package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.Plane: ImageVector
    get() {
        if (_Plane != null) {
            return _Plane!!
        }
        _Plane = ImageVector.Builder(
            name = "Plane",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.868f, 2.504f)
                lineToRelative(3.712f, 6.496f)
                horizontalLineToRelative(3.42f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 6f)
                horizontalLineToRelative(-3.42f)
                lineToRelative(-3.712f, 6.496f)
                arcToRelative(1f, 1f, 0f, false, true, -0.868f, 0.504f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.962f, -1.275f)
                lineToRelative(1.636f, -5.725f)
                horizontalLineToRelative(-2.26f)
                lineToRelative(-1.707f, 1.707f)
                arcToRelative(1f, 1f, 0f, false, true, -0.707f, 0.293f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.894f, -1.447f)
                lineToRelative(1.776f, -3.553f)
                lineToRelative(-1.776f, -3.553f)
                arcToRelative(1f, 1f, 0f, false, true, 0.894f, -1.447f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.707f, 0.293f)
                lineToRelative(1.707f, 1.707f)
                horizontalLineToRelative(2.26f)
                lineToRelative(-1.636f, -5.725f)
                arcToRelative(1f, 1f, 0f, false, true, 0.962f, -1.275f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.868f, 0.504f)
            }
        }.build()
        return _Plane!!
    }

@Suppress("ObjectPropertyName")
private var _Plane: ImageVector? = null
