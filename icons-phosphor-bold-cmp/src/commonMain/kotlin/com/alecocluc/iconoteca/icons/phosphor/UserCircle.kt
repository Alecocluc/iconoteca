package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.UserCircle: ImageVector
    get() {
        if (_UserCircle != null) {
            return _UserCircle!!
        }
        _UserCircle = ImageVector.Builder(
            name = "UserCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveTo(79.57f, 196.57f)
                arcToRelative(60f, 60f, 0f, false, true, 96.86f, 0f)
                arcToRelative(83.72f, 83.72f, 0f, false, true, -96.86f, 0f)
                close()
                moveTo(100f, 120f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 100f, 120f)
                close()
                moveTo(194f, 179.94f)
                arcToRelative(83.48f, 83.48f, 0f, false, false, -29f, -23.42f)
                arcToRelative(52f, 52f, 0f, true, false, -74f, 0f)
                arcToRelative(83.48f, 83.48f, 0f, false, false, -29f, 23.42f)
                arcToRelative(84f, 84f, 0f, true, true, 131.9f, 0f)
                close()
            }
        }.build()
        return _UserCircle!!
    }

@Suppress("ObjectPropertyName")
private var _UserCircle: ImageVector? = null
