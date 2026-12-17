package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Lens: ImageVector
    get() {
        if (_Lens != null) {
            return _Lens!!
        }
        _Lens = ImageVector.Builder(
            name = "Lens",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.255f, 3.5f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(4.255f)
                lineToRelative(3.75f, 4.715f)
                close()
                moveTo(3.5f, 8.955f)
                verticalLineToRelative(7.125f)
                horizontalLineToRelative(5.665f)
                close()
                moveTo(19.545f, 3.5f)
                horizontalLineTo(10.02f)
                lineTo(8.87f, 8.635f)
                close()
                moveToRelative(-0.9f, 17f)
                horizontalLineTo(20.5f)
                verticalLineToRelative(-8.4f)
                lineToRelative(-4.32f, -2.105f)
                close()
                moveToRelative(-5.79f, -12.95f)
                lineToRelative(7.645f, 3.72f)
                verticalLineToRelative(-7.4f)
                close()
                moveTo(3.5f, 16.825f)
                verticalLineTo(20.5f)
                horizontalLineToRelative(6.88f)
                lineToRelative(2.875f, -3.675f)
                close()
                moveToRelative(7.83f, 3.675f)
                horizontalLineToRelative(6.545f)
                lineToRelative(-1.51f, -6.435f)
                close()
                moveTo(0f, 0f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(24f)
                horizontalLineTo(0f)
                close()
            }
        }.build()
        return _Lens!!
    }

@Suppress("ObjectPropertyName")
private var _Lens: ImageVector? = null
