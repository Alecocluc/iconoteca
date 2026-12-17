package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Stack: ImageVector
    get() {
        if (_Stack != null) {
            return _Stack!!
        }
        _Stack = ImageVector.Builder(
            name = "Stack",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.18f, 173f)
                arcToRelative(6f, 6f, 0f, false, true, -2.16f, 8.2f)
                lineToRelative(-96f, 56f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 0f)
                lineToRelative(-96f, -56f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -10.36f)
                lineToRelative(93f, 54.23f)
                lineToRelative(93f, -54.23f)
                arcTo(6f, 6f, 0f, false, true, 229.18f, 173f)
                close()
                moveTo(221f, 122.82f)
                lineToRelative(-93f, 54.23f)
                lineTo(35f, 122.82f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 10.36f)
                lineToRelative(96f, 56f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 0f)
                lineToRelative(96f, -56f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -10.36f)
                close()
                moveTo(26f, 80f)
                arcToRelative(6f, 6f, 0f, false, true, 3f, -5.18f)
                lineToRelative(96f, -56f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 0f)
                lineToRelative(96f, 56f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 10.36f)
                lineToRelative(-96f, 56f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 0f)
                lineToRelative(-96f, -56f)
                arcTo(6f, 6f, 0f, false, true, 26f, 80f)
                close()
                moveToRelative(17.91f, 0f)
                lineTo(128f, 129.05f)
                lineTo(212.09f, 80f)
                lineTo(128f, 31f)
                close()
            }
        }.build()
        return _Stack!!
    }

@Suppress("ObjectPropertyName")
private var _Stack: ImageVector? = null
