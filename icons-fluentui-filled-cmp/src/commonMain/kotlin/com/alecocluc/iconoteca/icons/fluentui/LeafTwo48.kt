package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LeafTwo48: ImageVector
    get() {
        if (_LeafTwo48 != null) {
            return _LeafTwo48!!
        }
        _LeafTwo48 = ImageVector.Builder(
            name = "LeafTwo48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26.82f, 11.44f)
                arcTo(12.49f, 12.49f, 0f, false, false, 16.5f, 6f)
                horizontalLineTo(8.25f)
                arcTo(4.25f, 4.25f, 0f, false, false, 4f, 10.25f)
                verticalLineToRelative(8.25f)
                arcToRelative(12.5f, 12.5f, 0f, false, false, 11.65f, 12.47f)
                arcToRelative(15.5f, 15.5f, 0f, false, true, 0.72f, -10.84f)
                lineToRelative(-5f, -5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, -1.77f)
                lineToRelative(4.5f, 4.5f)
                arcToRelative(15.52f, 15.52f, 0f, false, true, 9.19f, -6.42f)
                close()
                moveToRelative(-4.93f, 21.9f)
                curveToRelative(0.52f, 0.66f, 1.11f, 1.25f, 1.77f, 1.77f)
                lineToRelative(8.98f, -8.98f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.77f, -1.77f)
                lineToRelative(-8.98f, 8.98f)
                close()
                moveToRelative(-6.52f, 6.53f)
                lineToRelative(4.74f, -4.75f)
                arcTo(13.5f, 13.5f, 0f, false, true, 30.5f, 13f)
                horizontalLineToRelative(9.25f)
                curveTo(42.1f, 13f, 44f, 14.9f, 44f, 17.25f)
                verticalLineToRelative(9.25f)
                arcToRelative(13.5f, 13.5f, 0f, false, true, -22.12f, 10.39f)
                lineToRelative(-4.75f, 4.74f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                close()
            }
        }.build()
        return _LeafTwo48!!
    }

@Suppress("ObjectPropertyName")
private var _LeafTwo48: ImageVector? = null
