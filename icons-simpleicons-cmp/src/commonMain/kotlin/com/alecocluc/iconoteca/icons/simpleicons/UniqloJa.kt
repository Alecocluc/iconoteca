package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.UniqloJa: ImageVector
    get() {
        if (_UniqloJa != null) {
            return _UniqloJa!!
        }
        _UniqloJa = ImageVector.Builder(
            name = "UniqloJa",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0.01f)
                verticalLineToRelative(23.98f)
                horizontalLineToRelative(24f)
                verticalLineTo(0.01f)
                close()
                moveTo(4.291f, 3.29f)
                horizontalLineToRelative(4.553f)
                lineToRelative(0.006f, 5.803f)
                horizontalLineToRelative(1.511f)
                verticalLineToRelative(1.511f)
                horizontalLineToRelative(-6.82f)
                verticalLineTo(9.094f)
                horizontalLineToRelative(3.783f)
                verticalLineToRelative(-4.29f)
                horizontalLineTo(4.291f)
                close()
                moveToRelative(10.11f, 0f)
                horizontalLineToRelative(5.302f)
                verticalLineToRelative(1.514f)
                horizontalLineTo(14.4f)
                close()
                moveToRelative(-0.762f, 5.807f)
                horizontalLineToRelative(6.816f)
                verticalLineToRelative(1.511f)
                horizontalLineTo(13.64f)
                close()
                moveTo(4.29f, 13.385f)
                lineToRelative(6.072f, 0.002f)
                lineToRelative(-1.513f, 7.322f)
                horizontalLineTo(2.777f)
                lineToRelative(0.305f, -1.516f)
                horizontalLineToRelative(4.553f)
                lineToRelative(0.892f, -4.29f)
                horizontalLineTo(5.49f)
                lineToRelative(-0.457f, 2.148f)
                horizontalLineTo(3.521f)
                close()
                moveToRelative(9.348f, 0f)
                horizontalLineToRelative(6.816f)
                verticalLineToRelative(7.324f)
                horizontalLineTo(13.64f)
                close()
                moveToRelative(1.517f, 1.517f)
                verticalLineToRelative(4.291f)
                horizontalLineToRelative(3.787f)
                verticalLineToRelative(-4.29f)
                close()
            }
        }.build()
        return _UniqloJa!!
    }

@Suppress("ObjectPropertyName")
private var _UniqloJa: ImageVector? = null
