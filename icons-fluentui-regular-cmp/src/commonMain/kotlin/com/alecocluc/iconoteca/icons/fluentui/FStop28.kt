package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FStop28: ImageVector
    get() {
        if (_FStop28 != null) {
            return _FStop28!!
        }
        _FStop28 = ImageVector.Builder(
            name = "FStop28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.35f, 7.94f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 5.67f, -3.16f)
                lineToRelative(0.47f, 0.17f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.52f, -1.4f)
                lineToRelative(-0.47f, -0.18f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -7.66f, 4.28f)
                lineTo(13.03f, 12f)
                horizontalLineTo(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(4.99f)
                lineToRelative(-1.1f, 5.56f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -5.66f, 3.16f)
                lineToRelative(-0.47f, -0.17f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.52f, 1.4f)
                lineToRelative(0.47f, 0.18f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, 7.66f, -4.28f)
                lineToRelative(1.14f, -5.85f)
                horizontalLineToRelative(4.99f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.7f)
                lineToRelative(0.8f, -4.06f)
                close()
            }
        }.build()
        return _FStop28!!
    }

@Suppress("ObjectPropertyName")
private var _FStop28: ImageVector? = null
