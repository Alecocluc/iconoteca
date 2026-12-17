package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CodeBlock32: ImageVector
    get() {
        if (_CodeBlock32 != null) {
            return _CodeBlock32!!
        }
        _CodeBlock32 = ImageVector.Builder(
            name = "CodeBlock32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.03f to Color(0xFFE67EEA), 0.44f to Color(0xFFAD64D7), 1f to Color(0xFF794DC5), start = Offset(9.34f, 3f), end = Offset(23.6f, 29f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFF9DCFA), start = Offset(11.27f, 10.46f), end = Offset(18.32f, 28.71f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13.7f, 10.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.4f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.4f)
                lineTo(9.42f, 16f)
                lineToRelative(4.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                close()
                moveToRelative(4.6f, 1.4f)
                lineToRelative(4.29f, 4.3f)
                lineToRelative(-4.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineToRelative(5f, -5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                lineToRelative(-5f, -5f)
                arcToRelative(1f, 1f, 0f, true, false, -1.42f, 1.4f)
                close()
            }
        }.build()
        return _CodeBlock32!!
    }

@Suppress("ObjectPropertyName")
private var _CodeBlock32: ImageVector? = null
