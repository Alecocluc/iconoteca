package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Poll24: ImageVector
    get() {
        if (_Poll24 != null) {
            return _Poll24!!
        }
        _Poll24 = ImageVector.Builder(
            name = "Poll24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6D37CD), 1f to Color(0xFFEA71EF), start = Offset(14.05f, 18.34f), end = Offset(10.88f, 1.83f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.75f, 2f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, 2.75f)
                verticalLineToRelative(14.5f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, -5.5f, 0f)
                verticalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 11.75f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE23CB4), 1f to Color(0xFFEA71EF), start = Offset(21.05f, 19.25f), end = Offset(19.24f, 6.68f), tileMode = TileMode.Clamp),
            ) {
                moveTo(21.5f, 9.75f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -5.5f, 0f)
                verticalLineToRelative(9.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 5.5f, 0f)
                verticalLineToRelative(-9.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0078D4), start = Offset(2.69f, 12.42f), end = Offset(12.66f, 18.91f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.5f, 14.75f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -5.5f, 0f)
                verticalLineToRelative(4.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 5.5f, 0f)
                verticalLineToRelative(-4.5f)
                close()
            }
        }.build()
        return _Poll24!!
    }

@Suppress("ObjectPropertyName")
private var _Poll24: ImageVector? = null
