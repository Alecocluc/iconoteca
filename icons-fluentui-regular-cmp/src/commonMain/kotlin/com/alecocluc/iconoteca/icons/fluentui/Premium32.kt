package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Premium32: ImageVector
    get() {
        if (_Premium32 != null) {
            return _Premium32!!
        }
        _Premium32 = ImageVector.Builder(
            name = "Premium32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -0.9f, 0.55f)
                lineToRelative(-4f, 8f)
                arcToRelative(1f, 1f, 0f, false, false, 0.12f, 1.08f)
                lineToRelative(13f, 16f)
                arcToRelative(1f, 1f, 0f, false, false, 1.56f, 0f)
                lineToRelative(13f, -16f)
                arcToRelative(1f, 1f, 0f, false, false, 0.11f, -1.08f)
                lineToRelative(-4f, -8f)
                arcTo(1f, 1f, 0f, false, false, 25f, 4f)
                horizontalLineTo(7f)
                close()
                moveToRelative(-2.38f, 8f)
                lineToRelative(3f, -6f)
                horizontalLineToRelative(4.1f)
                lineToRelative(-1.5f, 6f)
                horizontalLineToRelative(-5.6f)
                close()
                moveToRelative(0.48f, 2f)
                horizontalLineToRelative(5.17f)
                lineToRelative(3.22f, 10.33f)
                lineTo(5.1f, 14f)
                close()
                moveToRelative(7.26f, 0f)
                horizontalLineToRelative(7.28f)
                lineTo(16f, 25.65f)
                lineTo(12.36f, 14f)
                close()
                moveToRelative(9.38f, 0f)
                horizontalLineToRelative(5.16f)
                lineToRelative(-8.4f, 10.33f)
                lineTo(21.75f, 14f)
                close()
                moveToRelative(5.64f, -2f)
                horizontalLineToRelative(-5.6f)
                lineToRelative(-1.5f, -6f)
                horizontalLineToRelative(4.1f)
                lineToRelative(3f, 6f)
                close()
                moveToRelative(-7.66f, 0f)
                horizontalLineToRelative(-7.44f)
                lineToRelative(1.5f, -6f)
                horizontalLineToRelative(4.44f)
                lineToRelative(1.5f, 6f)
                close()
            }
        }.build()
        return _Premium32!!
    }

@Suppress("ObjectPropertyName")
private var _Premium32: ImageVector? = null
