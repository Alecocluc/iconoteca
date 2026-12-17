package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Wpexplorer: ImageVector
    get() {
        if (_Wpexplorer != null) {
            return _Wpexplorer!!
        }
        _Wpexplorer = ImageVector.Builder(
            name = "Wpexplorer",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 12f)
                arcTo(12f, 12f, 0f, true, true, 12f, 0f)
                arcToRelative(12.008f, 12.008f, 0f, false, true, 12f, 12f)
                close()
                moveToRelative(-1.5f, 0f)
                arcTo(10.5f, 10.5f, 0f, true, false, 12f, 22.5f)
                arcTo(10.516f, 10.516f, 0f, false, false, 22.5f, 12f)
                close()
                moveTo(7.542f, 5.841f)
                lineToRelative(4.074f, 1.739f)
                lineToRelative(-1.739f, 4.073f)
                lineTo(5.8f, 9.914f)
                lineToRelative(1.742f, -4.073f)
                close()
                moveToRelative(5.158f, 7.926f)
                lineToRelative(2.185f, 4.406f)
                horizontalLineTo(14.2f)
                lineToRelative(-2.343f, -4.687f)
                lineToRelative(-2.295f, 4.687f)
                horizontalLineToRelative(-0.656f)
                lineToRelative(2.4f, -5.01f)
                lineToRelative(-1.046f, -0.441f)
                lineToRelative(0.282f, -0.656f)
                lineToRelative(3.215f, 1.364f)
                lineToRelative(-0.281f, 0.67f)
                close()
                moveToRelative(-0.553f, -5.451f)
                lineToRelative(3.216f, 1.378f)
                lineToRelative(-1.378f, 3.2f)
                lineToRelative(-3.2f, -1.364f)
                lineToRelative(1.364f, -3.215f)
                close()
                moveToRelative(3.764f, 2.011f)
                lineToRelative(2.56f, 1.082f)
                lineToRelative(-1.1f, 2.546f)
                lineToRelative(-2.545f, -1.083f)
                lineToRelative(1.082f, -2.545f)
                close()
            }
        }.build()
        return _Wpexplorer!!
    }

@Suppress("ObjectPropertyName")
private var _Wpexplorer: ImageVector? = null
