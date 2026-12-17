package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Rss16: ImageVector
    get() {
        if (_Rss16 != null) {
            return _Rss16!!
        }
        _Rss16 = ImageVector.Builder(
            name = "Rss16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 2f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                close()
                moveToRelative(-6f, 9.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveToRelative(3f, -0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                arcTo(3.5f, 3.5f, 0f, false, true, 9f, 10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                arcTo(5.5f, 5.5f, 0f, false, false, 5.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 6.5f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _Rss16!!
    }

@Suppress("ObjectPropertyName")
private var _Rss16: ImageVector? = null
