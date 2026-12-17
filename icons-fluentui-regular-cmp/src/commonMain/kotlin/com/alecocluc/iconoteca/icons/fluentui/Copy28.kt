package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Copy28: ImageVector
    get() {
        if (_Copy28 != null) {
            return _Copy28!!
        }
        _Copy28 = ImageVector.Builder(
            name = "Copy28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 9.5f)
                horizontalLineTo(6.75f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(6.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(21f)
                horizontalLineTo(17f)
                verticalLineToRelative(0.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 13.25f, 25f)
                horizontalLineToRelative(-6.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineToRelative(-9.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 8f)
                horizontalLineTo(10f)
                verticalLineToRelative(1.5f)
                close()
                moveTo(21.25f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                verticalLineToRelative(9.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 20f)
                horizontalLineToRelative(-6.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 11f, 16.25f)
                verticalLineToRelative(-9.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 14.75f, 3f)
                horizontalLineToRelative(6.5f)
                close()
                moveToRelative(-6.5f, 1.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(6.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _Copy28!!
    }

@Suppress("ObjectPropertyName")
private var _Copy28: ImageVector? = null
