package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.History48: ImageVector
    get() {
        if (_History48 != null) {
            return _History48!!
        }
        _History48 = ImageVector.Builder(
            name = "History48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFD373FC), 1f to Color(0xFF6D37CD), start = Offset(20.31f, 37.81f), end = Offset(44.73f, 28.3f), tileMode = TileMode.Clamp),
            ) {
                moveTo(23.5f, 13f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(23f)
                horizontalLineToRelative(5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-7f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-10f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(6f, 8.12f), end = Offset(15.66f, 48.58f), tileMode = TileMode.Clamp),
            ) {
                moveTo(24f, 9f)
                arcTo(15f, 15f, 0f, true, true, 9.17f, 21.73f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.96f, -0.46f)
                arcToRelative(18f, 18f, 0f, true, false, 5.8f, -10.7f)
                verticalLineTo(7.51f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3.01f, 0f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-3.7f)
                curveToRelative(2.68f, -2.48f, 6.26f, -4f, 10.2f, -4f)
                close()
            }
        }.build()
        return _History48!!
    }

@Suppress("ObjectPropertyName")
private var _History48: ImageVector? = null
