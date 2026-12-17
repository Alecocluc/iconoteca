package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Rss20: ImageVector
    get() {
        if (_Rss20 != null) {
            return _Rss20!!
        }
        _Rss20 = ImageVector.Builder(
            name = "Rss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(0.5f, 3f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 7.5f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                arcTo(6.5f, 6.5f, 0f, false, false, 6.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveTo(6f, 9.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(7f, 14f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
            }
        }.build()
        return _Rss20!!
    }

@Suppress("ObjectPropertyName")
private var _Rss20: ImageVector? = null
