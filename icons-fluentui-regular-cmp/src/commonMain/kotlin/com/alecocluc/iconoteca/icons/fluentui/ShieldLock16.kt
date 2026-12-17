package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShieldLock16: ImageVector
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
                moveTo(7.65f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                arcTo(5.71f, 5.71f, 0f, false, false, 12.5f, 4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(0.9f)
                curveToRelative(-0.3f, -0.17f, -0.64f, -0.3f, -1f, -0.36f)
                verticalLineToRelative(-0.06f)
                arcToRelative(6.64f, 6.64f, 0f, false, true, -4f, -1.8f)
                arcToRelative(6.65f, 6.65f, 0f, false, true, -4f, 1.8f)
                verticalLineTo(7.5f)
                curveToRelative(0f, 1.43f, 0.36f, 2.57f, 1.02f, 3.45f)
                arcTo(5.54f, 5.54f, 0f, false, false, 7f, 12.55f)
                verticalLineToRelative(1.1f)
                arcTo(6.24f, 6.24f, 0f, false, true, 3f, 7.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                curveToRelative(1.53f, 0f, 2.9f, -0.61f, 4.15f, -1.85f)
                close()
                moveTo(9.5f, 8f)
                verticalLineToRelative(1f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-0.5f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
                moveToRelative(1f, 1f)
                verticalLineTo(8f)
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
        return _ShieldLock16!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldLock16: ImageVector? = null
