package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Maximize48: ImageVector
    get() {
        if (_Maximize48 != null) {
            return _Maximize48!!
        }
        _Maximize48 = ImageVector.Builder(
            name = "Maximize48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 11.25f)
                curveTo(6f, 8.35f, 8.35f, 6f, 11.25f, 6f)
                horizontalLineToRelative(25.5f)
                curveTo(39.65f, 6f, 42f, 8.35f, 42f, 11.25f)
                verticalLineToRelative(25.5f)
                curveToRelative(0f, 2.9f, -2.35f, 5.25f, -5.25f, 5.25f)
                horizontalLineToRelative(-25.5f)
                arcTo(5.25f, 5.25f, 0f, false, true, 6f, 36.75f)
                verticalLineToRelative(-25.5f)
                close()
                moveToRelative(5.25f, -2.75f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, 2.75f)
                verticalLineToRelative(25.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, 2.75f)
                horizontalLineToRelative(25.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, -2.75f)
                verticalLineToRelative(-25.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, -2.75f)
                horizontalLineToRelative(-25.5f)
                close()
            }
        }.build()
        return _Maximize48!!
    }

@Suppress("ObjectPropertyName")
private var _Maximize48: ImageVector? = null
