package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.ZoomOut32: ImageVector
    get() {
        if (_ZoomOut32 != null) {
            return _ZoomOut32!!
        }
        _ZoomOut32 = ImageVector.Builder(
            name = "ZoomOut32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.5f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(10f)
                close()
                moveToRelative(-5f, -11f)
                arcToRelative(11.5f, 11.5f, 0f, false, true, 8.48f, 19.27f)
                lineToRelative(6.87f, 6.88f)
                lineToRelative(0.07f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-0.07f, -0.07f)
                lineToRelative(-6.88f, -6.87f)
                arcTo(11.5f, 11.5f, 0f, true, true, 13.5f, 2f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(10.5f, 10.5f, 0f, true, false, 0f, 21f)
                arcToRelative(10.5f, 10.5f, 0f, false, false, 0f, -21f)
                close()
            }
        }.build()
        return _ZoomOut32!!
    }

@Suppress("ObjectPropertyName")
private var _ZoomOut32: ImageVector? = null
