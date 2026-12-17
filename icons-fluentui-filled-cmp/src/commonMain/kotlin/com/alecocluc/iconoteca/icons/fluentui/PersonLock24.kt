package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonLock24: ImageVector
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
                moveTo(14f, 14.05f)
                verticalLineTo(14f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 14f, 2f, 15f, 2f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, 0.18f, 1.13f, 0.51f, 1.6f)
                curveTo(4.06f, 20.92f, 6.58f, 22f, 10f, 22f)
                curveToRelative(0.71f, 0f, 1.39f, -0.05f, 2.03f, -0.14f)
                arcToRelative(2.51f, 2.51f, 0f, false, true, -0.03f, -0.36f)
                verticalLineToRelative(-5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2f, -2.45f)
                close()
                moveTo(10f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(5f, 13f)
                verticalLineToRelative(-1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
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
                close()
                moveToRelative(1.5f, -1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
                moveToRelative(2f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
            }
        }.build()
        return _PersonLock24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonLock24: ImageVector? = null
