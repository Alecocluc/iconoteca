package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ZoomOut24: ImageVector
    get() {
        if (_ZoomOut24 != null) {
            return _ZoomOut24!!
        }
        _ZoomOut24 = ImageVector.Builder(
            name = "ZoomOut24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.75f, 9.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(5.5f)
                close()
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, false, true, 6.16f, 13.1f)
                lineToRelative(4.62f, 4.62f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-4.62f, -4.62f)
                arcTo(8f, 8f, 0f, true, true, 10f, 2f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 0f, 13f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0f, -13f)
                close()
            }
        }.build()
        return _ZoomOut24!!
    }

@Suppress("ObjectPropertyName")
private var _ZoomOut24: ImageVector? = null
