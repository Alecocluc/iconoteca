package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LockMultiple24: ImageVector
    get() {
        if (_LockMultiple24 != null) {
            return _LockMultiple24!!
        }
        _LockMultiple24 = ImageVector.Builder(
            name = "LockMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.49f, 10f)
                curveToRelative(0.9f, 0.58f, 1.5f, 1.6f, 1.5f, 2.75f)
                verticalLineToRelative(3.5f)
                arcTo(5.75f, 5.75f, 0f, false, true, 14.26f, 22f)
                horizontalLineToRelative(-4.5f)
                curveToRelative(-1.16f, 0f, -2.17f, -0.6f, -2.75f, -1.5f)
                horizontalLineToRelative(7.25f)
                curveToRelative(2.35f, 0f, 4.25f, -1.9f, 4.25f, -4.25f)
                verticalLineToRelative(-6f)
                lineToRelative(-0.01f, -0.24f)
                close()
                moveToRelative(-7.74f, -9f)
                curveTo(13.1f, 1f, 15f, 2.9f, 15f, 5.25f)
                verticalLineToRelative(1.84f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 2.5f, 3.16f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-7f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 16.25f)
                verticalLineToRelative(-6f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 2.5f, -3.16f)
                verticalLineTo(5.25f)
                curveTo(6.5f, 2.9f, 8.4f, 1f, 10.75f, 1f)
                close()
                moveToRelative(-3.5f, 7.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(7f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(3.5f, 3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(0f, -9.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 8f, 5.25f)
                verticalLineTo(7f)
                horizontalLineToRelative(5.5f)
                verticalLineTo(5.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, -2.75f)
                close()
            }
        }.build()
        return _LockMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _LockMultiple24: ImageVector? = null
