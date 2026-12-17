package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Link20: ImageVector
    get() {
        if (_Link20 != null) {
            return _Link20!!
        }
        _Link20 = ImageVector.Builder(
            name = "Link20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF2764E7), start = Offset(-3.14f, 2.5f), end = Offset(3.2f, 21.58f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 6f)
                arcToRelative(4f, 4f, 0f, false, true, 0.2f, 8f)
                horizontalLineTo(12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(14f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.16f, -5f)
                horizontalLineTo(12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(14f)
                close()
                moveTo(8f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.16f, 5f)
                horizontalLineTo(8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, true, -0.2f, -8f)
                horizontalLineTo(8f)
                close()
                moveTo(6.25f, 9.25f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-7.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(7.6f)
                horizontalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _Link20!!
    }

@Suppress("ObjectPropertyName")
private var _Link20: ImageVector? = null
