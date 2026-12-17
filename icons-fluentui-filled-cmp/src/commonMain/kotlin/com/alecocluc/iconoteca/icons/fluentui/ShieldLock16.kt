package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShieldLock16: ImageVector
    get() {
        if (_ShieldLock16 != null) {
            return _ShieldLock16!!
        }
        _ShieldLock16 = ImageVector.Builder(
            name = "ShieldLock16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.35f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                arcTo(5.72f, 5.72f, 0f, false, true, 3.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 2.92f, 1.35f, 5f, 4f, 6.15f)
                verticalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, true, 1.5f, -1.94f)
                verticalLineTo(8f)
                arcTo(3f, 3f, 0f, false, true, 13f, 5.4f)
                verticalLineToRelative(-0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                curveToRelative(-1.53f, 0f, -2.9f, -0.61f, -4.15f, -1.85f)
                close()
                moveTo(9.5f, 9f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(0.5f)
                close()
                moveToRelative(1f, -1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
                moveToRelative(1.75f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
            }
        }.build()
        return _ShieldLock16!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldLock16: ImageVector? = null
