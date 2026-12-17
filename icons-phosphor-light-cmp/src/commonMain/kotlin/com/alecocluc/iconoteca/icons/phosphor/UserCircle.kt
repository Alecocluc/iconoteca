package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.UserCircle: ImageVector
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
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveTo(71.44f, 198f)
                arcToRelative(66f, 66f, 0f, false, true, 113.12f, 0f)
                arcToRelative(89.8f, 89.8f, 0f, false, true, -113.12f, 0f)
                close()
                moveTo(94f, 120f)
                arcToRelative(34f, 34f, 0f, true, true, 34f, 34f)
                arcTo(34f, 34f, 0f, false, true, 94f, 120f)
                close()
                moveToRelative(99.51f, 69.64f)
                arcToRelative(77.53f, 77.53f, 0f, false, false, -40f, -31.38f)
                arcToRelative(46f, 46f, 0f, true, false, -51f, 0f)
                arcToRelative(77.53f, 77.53f, 0f, false, false, -40f, 31.38f)
                arcToRelative(90f, 90f, 0f, true, true, 131f, 0f)
                close()
            }
        }.build()
        return _UserCircle!!
    }

@Suppress("ObjectPropertyName")
private var _UserCircle: ImageVector? = null
