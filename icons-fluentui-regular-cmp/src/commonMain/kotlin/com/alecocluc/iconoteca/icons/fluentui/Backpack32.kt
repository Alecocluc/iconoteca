package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Backpack32: ImageVector
    get() {
        if (_Backpack32 != null) {
            return _Backpack32!!
        }
        _Backpack32 = ImageVector.Builder(
            name = "Backpack32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 12f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(-2f, 4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                horizontalLineToRelative(-8f)
                close()
                moveToRelative(4f, -14f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(0.83f)
                arcTo(10f, 10f, 0f, false, false, 6f, 16f)
                verticalLineToRelative(9f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, 5f)
                horizontalLineToRelative(10f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, -5f)
                verticalLineToRelative(-9f)
                arcToRelative(10f, 10f, 0f, false, false, -6f, -9.17f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                close()
                moveToRelative(8f, 18f)
                horizontalLineTo(8f)
                verticalLineToRelative(-4f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(-12f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(3f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(11f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(4f, -19f)
                curveToRelative(-0.68f, 0f, -1.35f, 0.07f, -2f, 0.2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(0.2f)
                curveToRelative(-0.65f, -0.13f, -1.32f, -0.2f, -2f, -0.2f)
                close()
            }
        }.build()
        return _Backpack32!!
    }

@Suppress("ObjectPropertyName")
private var _Backpack32: ImageVector? = null
