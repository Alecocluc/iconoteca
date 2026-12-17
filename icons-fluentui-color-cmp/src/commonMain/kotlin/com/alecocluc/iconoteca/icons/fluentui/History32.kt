package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.History32: ImageVector
    get() {
        if (_History32 != null) {
            return _History32!!
        }
        _History32 = ImageVector.Builder(
            name = "History32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFD373FC), 1f to Color(0xFF6D37CD), start = Offset(13.23f, 26.13f), end = Offset(31.42f, 18.86f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.75f, 8f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(15f)
                horizontalLineToRelative(3.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(3f, 4.53f), end = Offset(9.98f, 33.75f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 5.5f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, -10.48f, 9.83f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, -0.16f)
                lineTo(3f, 16f)
                arcToRelative(13f, 13f, 0f, true, false, 4.5f, -9.84f)
                verticalLineTo(4.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(9.2f)
                curveToRelative(1.83f, -1.56f, 4.2f, -2.5f, 6.8f, -2.5f)
                close()
            }
        }.build()
        return _History32!!
    }

@Suppress("ObjectPropertyName")
private var _History32: ImageVector? = null
