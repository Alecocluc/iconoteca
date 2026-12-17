package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Options24: ImageVector
    get() {
        if (_Options24 != null) {
            return _Options24!!
        }
        _Options24 = ImageVector.Builder(
            name = "Options24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.75f, 14.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.16f, 2.5f)
                horizontalLineToRelative(9.34f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-9.44f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -6.32f, 0f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(2.94f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.16f, -2.5f)
                close()
                moveTo(15.25f, 3f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.16f, 2.5f)
                horizontalLineToRelative(2.84f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-2.94f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -6.32f, 0f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(9.44f)
                arcTo(3.25f, 3.25f, 0f, false, true, 15.25f, 3f)
                close()
            }
        }.build()
        return _Options24!!
    }

@Suppress("ObjectPropertyName")
private var _Options24: ImageVector? = null
