package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.UserCircle: ImageVector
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
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveTo(74.08f, 197.5f)
                arcToRelative(64f, 64f, 0f, false, true, 107.84f, 0f)
                arcToRelative(87.83f, 87.83f, 0f, false, true, -107.84f, 0f)
                close()
                moveTo(96f, 120f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, 32f)
                arcTo(32f, 32f, 0f, false, true, 96f, 120f)
                close()
                moveToRelative(97.76f, 66.41f)
                arcToRelative(79.66f, 79.66f, 0f, false, false, -36.06f, -28.75f)
                arcToRelative(48f, 48f, 0f, true, false, -59.4f, 0f)
                arcToRelative(79.66f, 79.66f, 0f, false, false, -36.06f, 28.75f)
                arcToRelative(88f, 88f, 0f, true, true, 131.52f, 0f)
                close()
            }
        }.build()
        return _UserCircle!!
    }

@Suppress("ObjectPropertyName")
private var _UserCircle: ImageVector? = null
