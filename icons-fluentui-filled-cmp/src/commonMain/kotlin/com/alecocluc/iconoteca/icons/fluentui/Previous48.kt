package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Previous48: ImageVector
    get() {
        if (_Previous48 != null) {
            return _Previous48!!
        }
        _Previous48 = ImageVector.Builder(
            name = "Previous48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.25f, 6f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(33.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(7.25f)
                curveTo(6f, 6.56f, 6.56f, 6f, 7.25f, 6f)
                close()
                moveTo(42f, 9.26f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -5.09f, -2.68f)
                lineToRelative(-21.5f, 14.74f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, 5.36f)
                lineToRelative(21.5f, 14.74f)
                arcTo(3.25f, 3.25f, 0f, false, false, 42f, 38.74f)
                verticalLineTo(9.26f)
                close()
            }
        }.build()
        return _Previous48!!
    }

@Suppress("ObjectPropertyName")
private var _Previous48: ImageVector? = null
