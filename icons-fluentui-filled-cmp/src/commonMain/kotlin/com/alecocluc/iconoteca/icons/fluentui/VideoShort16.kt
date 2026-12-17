package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoShort16: ImageVector
    get() {
        if (_VideoShort16 != null) {
            return _VideoShort16!!
        }
        _VideoShort16 = ImageVector.Builder(
            name = "VideoShort16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13f, 3.5f)
                verticalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 12.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 1f)
                horizontalLineToRelative(5f)
                close()
                moveTo(7.53f, 5.9f)
                arcTo(1f, 1f, 0f, false, false, 6f, 6.75f)
                verticalLineToRelative(2.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.53f, 0.84f)
                lineToRelative(2f, -1.24f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.7f)
                lineToRelative(-2f, -1.25f)
                close()
            }
        }.build()
        return _VideoShort16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoShort16: ImageVector? = null
