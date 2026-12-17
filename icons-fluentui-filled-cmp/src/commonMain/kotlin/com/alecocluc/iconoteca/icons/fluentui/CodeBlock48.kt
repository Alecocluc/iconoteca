package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CodeBlock48: ImageVector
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
                fill = SolidColor(Color(0xFF000000)),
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
                moveToRelative(8.88f, 9.37f)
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
