package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CheckmarkLock16: ImageVector
    get() {
        if (_CheckmarkLock16 != null) {
            return _CheckmarkLock16!!
        }
        _CheckmarkLock16 = ImageVector.Builder(
            name = "CheckmarkLock16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 7f)
                arcToRelative(7f, 7f, 0f, false, true, 13.97f, -0.61f)
                arcTo(3f, 3f, 0f, false, false, 9.5f, 9f)
                verticalLineToRelative(0.06f)
                arcTo(2f, 2f, 0f, false, false, 8f, 11f)
                verticalLineToRelative(2.93f)
                arcTo(7f, 7f, 0f, false, true, 0f, 7f)
                close()
                moveToRelative(9.85f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2.9f, 2.9f)
                lineToRelative(-1.4f, -1.4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(5.9f, 9.1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3.25f, -3.25f)
                close()
                moveTo(10.5f, 9f)
                verticalLineToRelative(1f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-0.5f)
                verticalLineTo(9f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
                moveToRelative(1f, 1f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(1f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _CheckmarkLock16!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkLock16: ImageVector? = null
