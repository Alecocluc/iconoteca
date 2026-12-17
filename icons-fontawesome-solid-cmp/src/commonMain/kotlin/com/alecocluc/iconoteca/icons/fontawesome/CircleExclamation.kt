package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CircleExclamation: ImageVector
    get() {
        if (_CircleExclamation != null) {
            return _CircleExclamation!!
        }
        _CircleExclamation = ImageVector.Builder(
            name = "CircleExclamation",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 512f)
                arcToRelative(256f, 256f, 0f, true, true, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, true, 0f, 512f)
                close()
                moveToRelative(0f, -192f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                close()
                moveToRelative(0f, -192f)
                curveToRelative(-18.2f, 0f, -32.7f, 15.5f, -31.4f, 33.7f)
                lineToRelative(7.4f, 104f)
                curveToRelative(0.9f, 12.6f, 11.4f, 22.3f, 23.9f, 22.3f)
                curveToRelative(12.6f, 0f, 23f, -9.7f, 23.9f, -22.3f)
                lineToRelative(7.4f, -104f)
                curveToRelative(1.3f, -18.2f, -13.1f, -33.7f, -31.4f, -33.7f)
                close()
            }
        }.build()
        return _CircleExclamation!!
    }

@Suppress("ObjectPropertyName")
private var _CircleExclamation: ImageVector? = null
