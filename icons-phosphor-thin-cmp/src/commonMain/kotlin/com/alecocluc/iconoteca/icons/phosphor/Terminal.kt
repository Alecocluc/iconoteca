package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Terminal: ImageVector
    get() {
        if (_Terminal != null) {
            return _Terminal!!
        }
        _Terminal = ImageVector.Builder(
            name = "Terminal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(116f, 128f)
                arcToRelative(4f, 4f, 0f, false, true, -1.34f, 3f)
                lineToRelative(-72f, 64f)
                arcToRelative(4f, 4f, 0f, true, true, -5.32f, -6f)
                lineTo(106f, 128f)
                lineTo(37.34f, 67f)
                arcToRelative(4f, 4f, 0f, false, true, 5.32f, -6f)
                lineToRelative(72f, 64f)
                arcTo(4f, 4f, 0f, false, true, 116f, 128f)
                close()
                moveToRelative(100f, 60f)
                horizontalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _Terminal!!
    }

@Suppress("ObjectPropertyName")
private var _Terminal: ImageVector? = null
