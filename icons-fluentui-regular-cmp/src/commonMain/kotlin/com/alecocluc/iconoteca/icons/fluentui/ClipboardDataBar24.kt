package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClipboardDataBar24: ImageVector
    get() {
        if (_ClipboardDataBar24 != null) {
            return _ClipboardDataBar24!!
        }
        _ClipboardDataBar24 = ImageVector.Builder(
            name = "ClipboardDataBar24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.99f, 4f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -2.24f, -2f)
                horizontalLineToRelative(-3.5f)
                curveToRelative(-1.16f, 0f, -2.11f, 0.87f, -2.24f, 2f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 4f, 4f, 5f, 4f, 6.25f)
                verticalLineToRelative(13.5f)
                curveTo(4f, 20.99f, 5f, 22f, 6.25f, 22f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(6.25f)
                curveTo(20f, 5.01f, 19f, 4f, 17.75f, 4f)
                horizontalLineToRelative(-1.76f)
                close()
                moveToRelative(0f, 0.1f)
                lineToRelative(0.01f, 0.15f)
                verticalLineTo(4.1f)
                close()
                moveToRelative(-5.74f, 2.4f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.78f, 0f, 1.47f, -0.4f, 1.87f, -1f)
                horizontalLineToRelative(2.13f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.13f)
                curveToRelative(0.4f, 0.6f, 1.09f, 1f, 1.87f, 1f)
                close()
                moveToRelative(0f, -3f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(6.25f, 10.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-3f)
                close()
                moveTo(12f, 11f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(9f, 9.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _ClipboardDataBar24!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardDataBar24: ImageVector? = null
