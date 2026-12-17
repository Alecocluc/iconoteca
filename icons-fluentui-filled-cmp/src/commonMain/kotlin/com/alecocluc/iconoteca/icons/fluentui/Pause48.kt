package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pause48: ImageVector
    get() {
        if (_Pause48 != null) {
            return _Pause48!!
        }
        _Pause48 = ImageVector.Builder(
            name = "Pause48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.75f, 6f)
                arcTo(3.75f, 3.75f, 0f, false, false, 8f, 9.75f)
                verticalLineToRelative(28.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 11.75f, 42f)
                horizontalLineToRelative(6.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 22f, 38.25f)
                verticalLineTo(9.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 18.25f, 6f)
                horizontalLineToRelative(-6.5f)
                close()
                moveToRelative(18f, 0f)
                arcTo(3.75f, 3.75f, 0f, false, false, 26f, 9.75f)
                verticalLineToRelative(28.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 29.75f, 42f)
                horizontalLineToRelative(6.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 40f, 38.25f)
                verticalLineTo(9.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 36.25f, 6f)
                horizontalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _Pause48!!
    }

@Suppress("ObjectPropertyName")
private var _Pause48: ImageVector? = null
