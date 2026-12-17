package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Note28: ImageVector
    get() {
        if (_Note28 != null) {
            return _Note28!!
        }
        _Note28 = ImageVector.Builder(
            name = "Note28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                verticalLineTo(15f)
                horizontalLineToRelative(-6.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 15f, 18.75f)
                verticalLineTo(25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(6.75f)
                close()
                moveTo(16.5f, 25f)
                horizontalLineToRelative(0.06f)
                lineTo(25f, 16.56f)
                verticalLineToRelative(-0.06f)
                horizontalLineToRelative(-6.25f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineTo(25f)
                close()
            }
        }.build()
        return _Note28!!
    }

@Suppress("ObjectPropertyName")
private var _Note28: ImageVector? = null
