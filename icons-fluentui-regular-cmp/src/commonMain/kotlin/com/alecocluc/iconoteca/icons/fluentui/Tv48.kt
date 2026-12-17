package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Tv48: ImageVector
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
                moveTo(8.75f, 8f)
                arcTo(4.75f, 4.75f, 0f, false, false, 4f, 12.75f)
                verticalLineToRelative(18.5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 8.75f, 36f)
                horizontalLineToRelative(30.5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 44f, 31.25f)
                verticalLineToRelative(-18.5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 39.25f, 8f)
                horizontalLineTo(8.75f)
                close()
                moveTo(6.5f, 12.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(30.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(18.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(8.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-18.5f)
                close()
                moveToRelative(4.75f, 26.75f)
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
