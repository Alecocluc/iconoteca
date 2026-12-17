package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Archive28: ImageVector
    get() {
        if (_Archive28 != null) {
            return _Archive28!!
        }
        _Archive28 = ImageVector.Builder(
            name = "Archive28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 4.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(19f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-19f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 6.5f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(1f, 5f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(10.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 19.25f, 25f)
                horizontalLineTo(8.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 4f, 20.25f)
                verticalLineTo(9.5f)
                close()
                moveToRelative(7.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                close()
            }
        }.build()
        return _Archive28!!
    }

@Suppress("ObjectPropertyName")
private var _Archive28: ImageVector? = null
