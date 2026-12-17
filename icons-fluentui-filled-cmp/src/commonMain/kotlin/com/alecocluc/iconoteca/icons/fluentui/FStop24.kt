package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FStop24: ImageVector
    get() {
        if (_FStop24 != null) {
            return _FStop24!!
        }
        _FStop24 = ImageVector.Builder(
            name = "FStop24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.44f, 6.57f)
                arcToRelative(3f, 3f, 0f, false, true, 3.94f, -2.33f)
                lineToRelative(0.6f, 0.2f)
                arcToRelative(1f, 1f, 0f, false, false, 0.65f, -1.88f)
                lineToRelative(-0.6f, -0.21f)
                arcToRelative(5f, 5f, 0f, false, false, -6.56f, 3.88f)
                lineToRelative(-0.73f, 4.27f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(3.4f)
                lineToRelative(-0.69f, 4.04f)
                arcToRelative(3f, 3f, 0f, false, true, -4.4f, 2.13f)
                lineToRelative(-0.08f, -0.05f)
                arcToRelative(1f, 1f, 0f, false, false, -0.96f, 1.76f)
                lineToRelative(0.07f, 0.04f)
                arcToRelative(5f, 5f, 0f, false, false, 7.34f, -3.54f)
                lineToRelative(0.75f, -4.38f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-3.23f)
                lineToRelative(0.67f, -3.93f)
                close()
            }
        }.build()
        return _FStop24!!
    }

@Suppress("ObjectPropertyName")
private var _FStop24: ImageVector? = null
