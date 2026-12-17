package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StackAdd24: ImageVector
    get() {
        if (_StackAdd24 != null) {
            return _StackAdd24!!
        }
        _StackAdd24 = ImageVector.Builder(
            name = "StackAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 7.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveTo(7f, 8f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(8f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(6f)
                verticalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(7f)
                close()
                moveToRelative(-0.5f, 6f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 6f, -9f)
                horizontalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-1.81f)
                arcTo(6.48f, 6.48f, 0f, false, false, 6.5f, 14f)
                close()
                moveToRelative(0f, 4.5f)
                arcTo(2f, 2f, 0f, false, true, 4.56f, 17f)
                horizontalLineTo(15.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(7.56f)
                arcToRelative(2f, 2f, 0f, false, true, 1.5f, 1.94f)
                verticalLineToRelative(5f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(9f, 21f)
                arcToRelative(2f, 2f, 0f, false, true, -1.94f, -1.5f)
                horizontalLineToRelative(9.19f)
                curveToRelative(2.35f, 0f, 4.25f, -1.9f, 4.25f, -4.25f)
                verticalLineToRelative(-5.19f)
                arcTo(2f, 2f, 0f, false, true, 22f, 12f)
                verticalLineToRelative(3.25f)
                arcTo(5.75f, 5.75f, 0f, false, true, 16.25f, 21f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _StackAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _StackAdd24: ImageVector? = null
