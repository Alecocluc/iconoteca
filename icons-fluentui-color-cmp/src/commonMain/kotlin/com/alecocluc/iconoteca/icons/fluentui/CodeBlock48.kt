package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CodeBlock48: ImageVector
    get() {
        if (_CodeBlock48 != null) {
            return _CodeBlock48!!
        }
        _CodeBlock48 = ImageVector.Builder(
            name = "CodeBlock48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.03f to Color(0xFFE67EEA), 0.44f to Color(0xFFAD64D7), 1f to Color(0xFF794DC5), start = Offset(14.78f, 6f), end = Offset(34.52f, 42f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 6f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(12f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(12f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFF9DCFA), start = Offset(17.16f, 15.69f), end = Offset(28.03f, 42.79f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20.88f, 15.37f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineTo(14.02f, 24f)
                lineToRelative(6.86f, 6.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineToRelative(-7.75f, -7.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                lineToRelative(7.75f, -7.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                close()
                moveToRelative(8f, 0f)
                lineToRelative(7.75f, 7.75f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineToRelative(-7.75f, 7.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineTo(33.98f, 24f)
                lineToRelative(-6.86f, -6.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, -1.76f)
                close()
            }
        }.build()
        return _CodeBlock48!!
    }

@Suppress("ObjectPropertyName")
private var _CodeBlock48: ImageVector? = null
