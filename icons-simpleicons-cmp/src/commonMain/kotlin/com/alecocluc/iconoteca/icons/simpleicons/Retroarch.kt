package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Retroarch: ImageVector
    get() {
        if (_Retroarch != null) {
            return _Retroarch!!
        }
        _Retroarch = ImageVector.Builder(
            name = "Retroarch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.84f, 5.76f)
                lineTo(8.4f, 7.68f)
                horizontalLineTo(5.28f)
                lineToRelative(-0.72f, 2.88f)
                horizontalLineTo(2.64f)
                lineToRelative(0.72f, -2.88f)
                horizontalLineTo(1.44f)
                lineTo(0f, 13.44f)
                horizontalLineToRelative(3.84f)
                lineToRelative(-0.48f, 1.92f)
                horizontalLineToRelative(3.36f)
                lineTo(4.2f, 18.24f)
                horizontalLineToRelative(2.82f)
                lineToRelative(2.34f, -2.88f)
                horizontalLineToRelative(5.28f)
                lineToRelative(2.34f, 2.88f)
                horizontalLineToRelative(2.82f)
                lineToRelative(-2.52f, -2.88f)
                horizontalLineToRelative(3.36f)
                lineToRelative(-0.48f, -1.92f)
                horizontalLineTo(24f)
                lineToRelative(-1.44f, -5.76f)
                horizontalLineToRelative(-1.92f)
                lineToRelative(0.72f, 2.88f)
                horizontalLineToRelative(-1.92f)
                lineToRelative(-0.72f, -2.88f)
                horizontalLineTo(15.6f)
                lineToRelative(1.56f, -1.92f)
                horizontalLineToRelative(-2.04f)
                lineToRelative(-1.68f, 1.92f)
                horizontalLineToRelative(-2.88f)
                lineTo(8.88f, 5.76f)
                close()
                moveToRelative(0.24f, 3.84f)
                horizontalLineTo(9f)
                verticalLineToRelative(1.92f)
                horizontalLineTo(7.08f)
                close()
                moveToRelative(7.925f, 0f)
                horizontalLineToRelative(1.92f)
                verticalLineToRelative(1.92f)
                horizontalLineToRelative(-1.92f)
                close()
            }
        }.build()
        return _Retroarch!!
    }

@Suppress("ObjectPropertyName")
private var _Retroarch: ImageVector? = null
