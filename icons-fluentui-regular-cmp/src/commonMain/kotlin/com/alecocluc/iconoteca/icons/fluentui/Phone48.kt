package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Phone48: ImageVector
    get() {
        if (_Phone48 != null) {
            return _Phone48!!
        }
        _Phone48 = ImageVector.Builder(
            name = "Phone48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.25f, 4f)
                arcTo(4.25f, 4.25f, 0f, false, false, 12f, 8.25f)
                verticalLineToRelative(31.5f)
                curveTo(12f, 42.1f, 13.9f, 44f, 16.25f, 44f)
                horizontalLineToRelative(15.5f)
                curveTo(34.1f, 44f, 36f, 42.1f, 36f, 39.75f)
                verticalLineTo(8.25f)
                curveTo(36f, 5.9f, 34.1f, 4f, 31.75f, 4f)
                horizontalLineToRelative(-15.5f)
                close()
                moveTo(14.5f, 8.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(15.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(31.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-15.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(8.25f)
                close()
                moveToRelative(6.75f, 27.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-5.5f)
                close()
            }
        }.build()
        return _Phone48!!
    }

@Suppress("ObjectPropertyName")
private var _Phone48: ImageVector? = null
