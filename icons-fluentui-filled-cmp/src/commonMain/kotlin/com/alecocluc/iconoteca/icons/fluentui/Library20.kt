package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Library20: ImageVector
    get() {
        if (_Library20 != null) {
            return _Library20!!
        }
        _Library20 = ImageVector.Builder(
            name = "Library20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 2f)
                curveTo(2.67f, 2f, 2f, 2.67f, 2f, 3.5f)
                verticalLineToRelative(12.98f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(3.5f)
                curveTo(6f, 2.67f, 5.33f, 2f, 4.5f, 2f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(5f, 0f)
                curveTo(7.67f, 2f, 7f, 2.67f, 7f, 3.5f)
                verticalLineToRelative(12.98f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(7.22f, 4.16f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.87f, -1.1f)
                lineToRelative(-0.75f, 0.2f)
                arcTo(1.5f, 1.5f, 0f, false, false, 12.04f, 7f)
                lineToRelative(2f, 9.8f)
                curveToRelative(0.18f, 0.84f, 1.02f, 1.36f, 1.84f, 1.15f)
                lineToRelative(0.99f, -0.25f)
                curveToRelative(0.79f, -0.2f, 1.27f, -1f, 1.1f, -1.78f)
                lineToRelative(-2.25f, -9.76f)
                close()
            }
        }.build()
        return _Library20!!
    }

@Suppress("ObjectPropertyName")
private var _Library20: ImageVector? = null
