package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Previous48: ImageVector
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
                moveTo(8.5f, 7.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(33.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(7.25f)
                close()
                moveToRelative(33.5f, 2f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -5.09f, -2.67f)
                lineToRelative(-21.5f, 14.74f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, 5.36f)
                lineToRelative(21.5f, 14.74f)
                arcTo(3.25f, 3.25f, 0f, false, false, 42f, 38.74f)
                verticalLineTo(9.26f)
                close()
                moveToRelative(-3.67f, -0.61f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.17f, 0.62f)
                verticalLineToRelative(29.48f)
                curveToRelative(0f, 0.6f, -0.68f, 0.96f, -1.17f, 0.62f)
                lineToRelative(-21.5f, -14.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.24f)
                lineToRelative(21.5f, -14.74f)
                close()
            }
        }.build()
        return _Previous48!!
    }

@Suppress("ObjectPropertyName")
private var _Previous48: ImageVector? = null
