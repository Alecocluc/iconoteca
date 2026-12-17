package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ZoomIn24: ImageVector
    get() {
        if (_ZoomIn24 != null) {
            return _ZoomIn24!!
        }
        _ZoomIn24 = ImageVector.Builder(
            name = "ZoomIn24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, false, true, 6.16f, 13.1f)
                lineToRelative(4.62f, 4.62f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-4.62f, -4.62f)
                arcTo(8f, 8f, 0f, true, true, 10f, 2f)
                close()
                moveToRelative(0f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                arcTo(0.75f, 0.75f, 0f, false, false, 10f, 6.5f)
                close()
            }
        }.build()
        return _ZoomIn24!!
    }

@Suppress("ObjectPropertyName")
private var _ZoomIn24: ImageVector? = null
