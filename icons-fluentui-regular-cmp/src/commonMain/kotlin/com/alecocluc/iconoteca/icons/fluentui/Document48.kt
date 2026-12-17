package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Document48: ImageVector
    get() {
        if (_Document48 != null) {
            return _Document48!!
        }
        _Document48 = ImageVector.Builder(
            name = "Document48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 8.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineTo(24f)
                verticalLineToRelative(9.25f)
                curveTo(24f, 18.1f, 25.9f, 20f, 28.25f, 20f)
                horizontalLineToRelative(9.25f)
                verticalLineToRelative(19.75f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-23.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(8.25f)
                close()
                moveToRelative(25.98f, 9.25f)
                horizontalLineToRelative(-8.23f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(7.52f)
                lineToRelative(9.98f, 9.98f)
                close()
                moveTo(12.25f, 4f)
                arcTo(4.25f, 4.25f, 0f, false, false, 8f, 8.25f)
                verticalLineToRelative(31.5f)
                curveTo(8f, 42.1f, 9.9f, 44f, 12.25f, 44f)
                horizontalLineToRelative(23.5f)
                curveTo(38.1f, 44f, 40f, 42.1f, 40f, 39.75f)
                verticalLineToRelative(-20.5f)
                curveToRelative(0f, -1.13f, -0.45f, -2.22f, -1.24f, -3.01f)
                lineToRelative(-11f, -11f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -3f, -1.24f)
                horizontalLineTo(12.25f)
                close()
            }
        }.build()
        return _Document48!!
    }

@Suppress("ObjectPropertyName")
private var _Document48: ImageVector? = null
