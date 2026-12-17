package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonLock24: ImageVector
    get() {
        if (_PersonLock24 != null) {
            return _PersonLock24!!
        }
        _PersonLock24 = ImageVector.Builder(
            name = "PersonLock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 14f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 14f, 2f, 15f, 2f, 16.25f)
                verticalLineToRelative(0.58f)
                curveToRelative(0f, 0.89f, 0.32f, 1.75f, 0.9f, 2.43f)
                curveTo(4.47f, 21.1f, 6.85f, 22f, 10f, 22f)
                curveToRelative(0.71f, 0f, 1.39f, -0.05f, 2.03f, -0.14f)
                arcToRelative(2.53f, 2.53f, 0f, false, true, -0.03f, -0.36f)
                verticalLineToRelative(-1.15f)
                curveToRelative(-0.61f, 0.1f, -1.28f, 0.15f, -2f, 0.15f)
                curveToRelative(-2.74f, 0f, -4.7f, -0.74f, -5.96f, -2.21f)
                curveToRelative(-0.34f, -0.4f, -0.54f, -0.93f, -0.54f, -1.46f)
                verticalLineToRelative(-0.58f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7.96f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 14.05f)
                verticalLineTo(14f)
                close()
                moveTo(10f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveTo(15f, 15f)
                horizontalLineToRelative(-0.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(20f)
                verticalLineToRelative(-1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(1.5f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(2f, 5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _PersonLock24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonLock24: ImageVector? = null
