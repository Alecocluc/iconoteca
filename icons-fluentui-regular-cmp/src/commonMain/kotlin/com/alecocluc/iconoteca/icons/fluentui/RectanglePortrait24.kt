package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RectanglePortrait24: ImageVector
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
                moveTo(7.25f, 22f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 18.75f)
                verticalLineTo(5.25f)
                curveTo(4f, 3.45f, 5.46f, 2f, 7.25f, 2f)
                horizontalLineToRelative(9.5f)
                curveTo(18.55f, 2f, 20f, 3.46f, 20f, 5.25f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-9.5f)
                close()
                moveTo(5.5f, 18.75f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-9.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(13.5f)
                close()
            }
        }.build()
        return _RectanglePortrait24!!
    }

@Suppress("ObjectPropertyName")
private var _RectanglePortrait24: ImageVector? = null
