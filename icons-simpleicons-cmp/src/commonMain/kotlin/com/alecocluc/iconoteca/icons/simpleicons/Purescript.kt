package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Purescript: ImageVector
    get() {
        if (_Purescript != null) {
            return _Purescript!!
        }
        _Purescript = ImageVector.Builder(
            name = "Purescript",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.166f, 4.6f)
                lineToRelative(-1.24f, 1.24f)
                lineToRelative(3.97f, 3.97f)
                lineToRelative(-3.97f, 3.97f)
                lineToRelative(1.24f, 1.24f)
                lineToRelative(4.58f, -4.6f)
                arcToRelative(0.87f, 0.87f, 0f, false, false, 0f, -1.23f)
                close()
                moveTo(6.955f, 6.74f)
                lineToRelative(1.87f, 1.75f)
                horizontalLineToRelative(8.23f)
                lineToRelative(-1.87f, -1.75f)
                close()
                moveToRelative(-2.1f, 2.24f)
                lineToRelative(-4.6f, 4.6f)
                arcToRelative(0.87f, 0.87f, 0f, false, false, 0f, 1.23f)
                lineToRelative(4.6f, 4.59f)
                lineToRelative(1.23f, -1.24f)
                lineToRelative(-3.97f, -3.97f)
                lineToRelative(3.97f, -3.97f)
                lineToRelative(-1.24f, -1.24f)
                close()
                moveToRelative(3.97f, 2.14f)
                lineToRelative(-1.87f, 1.76f)
                horizontalLineToRelative(8.23f)
                lineToRelative(1.87f, -1.76f)
                close()
                moveToRelative(-1.87f, 4.39f)
                lineToRelative(1.87f, 1.75f)
                horizontalLineToRelative(8.23f)
                lineToRelative(-1.87f, -1.75f)
                close()
            }
        }.build()
        return _Purescript!!
    }

@Suppress("ObjectPropertyName")
private var _Purescript: ImageVector? = null
