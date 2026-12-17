package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AppTitle24: ImageVector
    get() {
        if (_AppTitle24 != null) {
            return _AppTitle24!!
        }
        _AppTitle24 = ImageVector.Builder(
            name = "AppTitle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 20.5f)
                horizontalLineToRelative(14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(14.6f)
                horizontalLineToRelative(-14.5f)
                close()
                moveTo(16.25f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, true, 20f, 6.75f)
                verticalLineToRelative(8.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 16.25f, 19f)
                horizontalLineToRelative(-8.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 4f, 15.25f)
                verticalLineToRelative(-8.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 7.75f, 3f)
                horizontalLineToRelative(8.5f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineToRelative(-8.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(8.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                close()
            }
        }.build()
        return _AppTitle24!!
    }

@Suppress("ObjectPropertyName")
private var _AppTitle24: ImageVector? = null
