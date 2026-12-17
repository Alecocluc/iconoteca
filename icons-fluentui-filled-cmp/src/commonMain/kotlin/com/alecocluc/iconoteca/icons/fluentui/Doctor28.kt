package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Doctor28: ImageVector
    get() {
        if (_Doctor28 != null) {
            return _Doctor28!!
        }
        _Doctor28 = ImageVector.Builder(
            name = "Doctor28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.75f, 3f)
                curveTo(9.78f, 3f, 9f, 3.78f, 9f, 4.75f)
                verticalLineTo(9f)
                horizontalLineTo(4.75f)
                curveTo(3.78f, 9f, 3f, 9.78f, 3f, 10.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(9f)
                verticalLineToRelative(4.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(19f)
                horizontalLineToRelative(4.25f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-6.5f)
                curveTo(25f, 9.78f, 24.22f, 9f, 23.25f, 9f)
                horizontalLineTo(19f)
                verticalLineTo(4.75f)
                curveTo(19f, 3.78f, 18.22f, 3f, 17.25f, 3f)
                horizontalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _Doctor28!!
    }

@Suppress("ObjectPropertyName")
private var _Doctor28: ImageVector? = null
