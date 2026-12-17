package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RectanglePortrait24: ImageVector
    get() {
        if (_RectanglePortrait24 != null) {
            return _RectanglePortrait24!!
        }
        _RectanglePortrait24 = ImageVector.Builder(
            name = "RectanglePortrait24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 18.75f)
                curveTo(4f, 20.55f, 5.46f, 22f, 7.25f, 22f)
                horizontalLineToRelative(9.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(5.25f)
                curveTo(20f, 3.45f, 18.54f, 2f, 16.75f, 2f)
                horizontalLineToRelative(-9.5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4f, 5.25f)
                verticalLineToRelative(13.5f)
                close()
            }
        }.build()
        return _RectanglePortrait24!!
    }

@Suppress("ObjectPropertyName")
private var _RectanglePortrait24: ImageVector? = null
