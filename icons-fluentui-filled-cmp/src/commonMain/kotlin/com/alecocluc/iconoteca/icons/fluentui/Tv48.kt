package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Tv48: ImageVector
    get() {
        if (_Tv48 != null) {
            return _Tv48!!
        }
        _Tv48 = ImageVector.Builder(
            name = "Tv48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 12.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 8.75f, 8f)
                horizontalLineToRelative(30.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 44f, 12.75f)
                verticalLineToRelative(18.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 39.25f, 36f)
                horizontalLineTo(8.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 4f, 31.25f)
                verticalLineToRelative(-18.5f)
                close()
                moveToRelative(7.25f, 26.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(25.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-25.5f)
                close()
            }
        }.build()
        return _Tv48!!
    }

@Suppress("ObjectPropertyName")
private var _Tv48: ImageVector? = null
