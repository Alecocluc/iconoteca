package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pause28: ImageVector
    get() {
        if (_Pause28 != null) {
            return _Pause28!!
        }
        _Pause28 = ImageVector.Builder(
            name = "Pause28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 3f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4f, 5.75f)
                verticalLineToRelative(16.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineToRelative(3f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, -2.75f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 9.75f, 3f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(11.5f, 0f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, 2.75f)
                verticalLineToRelative(16.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18.25f, 25f)
                horizontalLineToRelative(3f)
                arcTo(2.75f, 2.75f, 0f, false, false, 24f, 22.25f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _Pause28!!
    }

@Suppress("ObjectPropertyName")
private var _Pause28: ImageVector? = null
