package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PhoneLock24: ImageVector
    get() {
        if (_PhoneLock24 != null) {
            return _PhoneLock24!!
        }
        _PhoneLock24 = ImageVector.Builder(
            name = "PhoneLock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.75f, 2f)
                curveTo(14.99f, 2f, 16f, 3f, 16f, 4.25f)
                verticalLineToRelative(6.59f)
                curveToRelative(-0.62f, 0.3f, -1.15f, 0.77f, -1.5f, 1.36f)
                verticalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(12f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.17f, 0.02f, 0.34f, 0.05f, 0.5f)
                horizontalLineToRelative(-5.8f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(4.25f)
                curveTo(4f, 3.01f, 5f, 2f, 6.25f, 2f)
                horizontalLineToRelative(7.5f)
                close()
                moveTo(15f, 14f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(0.5f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(1.5f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
                moveToRelative(2f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(-6.5f, -0.75f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.33f, 0.75f, 0.75f)
                close()
            }
        }.build()
        return _PhoneLock24!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneLock24: ImageVector? = null
