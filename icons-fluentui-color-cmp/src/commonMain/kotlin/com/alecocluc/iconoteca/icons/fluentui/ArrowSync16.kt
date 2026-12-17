package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ArrowSync16: ImageVector
    get() {
        if (_ArrowSync16 != null) {
            return _ArrowSync16!!
        }
        _ArrowSync16 = ImageVector.Builder(
            name = "ArrowSync16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF22918B), 1f to Color(0xFF20AC9D), start = Offset(11.2f, 13.04f), end = Offset(4.8f, 0.25f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.97f, 0.47f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(1.75f, 1.75f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineTo(8.03f, 5.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(0.43f, -0.43f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -2.28f, 7.92f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.96f, 1.15f)
                arcToRelative(5.99f, 5.99f, 0f, false, true, 3.3f, -10.59f)
                lineToRelative(-0.49f, -0.49f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveToRelative(3.81f, 3.02f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -0.1f)
                arcToRelative(5.99f, 5.99f, 0f, false, true, -3.3f, 10.59f)
                lineToRelative(0.49f, 0.49f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-1.75f, -1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(1.75f, -1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                lineToRelative(-0.43f, 0.43f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 2.28f, -7.92f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.05f)
                close()
            }
        }.build()
        return _ArrowSync16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSync16: ImageVector? = null
