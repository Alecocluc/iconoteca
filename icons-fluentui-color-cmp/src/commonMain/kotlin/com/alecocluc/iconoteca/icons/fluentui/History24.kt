package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.History24: ImageVector
    get() {
        if (_History24 != null) {
            return _History24!!
        }
        _History24 = ImageVector.Builder(
            name = "History24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFD373FC), 1f to Color(0xFF6D37CD), start = Offset(10.16f, 18.45f), end = Offset(22.09f, 13.41f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(3f, 4.06f), end = Offset(7.83f, 24.29f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 5f)
                arcToRelative(7f, 7f, 0f, true, true, -6.95f, 6.12f)
                arcToRelative(1f, 1f, 0f, true, false, -1.98f, -0.24f)
                arcTo(9f, 9f, 0f, true, false, 7f, 4.52f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(-0.6f)
                curveToRelative(1.05f, -0.64f, 2.28f, -1f, 3.6f, -1f)
                close()
            }
        }.build()
        return _History24!!
    }

@Suppress("ObjectPropertyName")
private var _History24: ImageVector? = null
