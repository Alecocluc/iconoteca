package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StackAdd24: ImageVector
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
                moveToRelative(8f, -1.5f)
                horizontalLineToRelative(-2.08f)
                arcTo(6.45f, 6.45f, 0f, false, false, 12.5f, 5f)
                horizontalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-1.81f)
                curveToRelative(0.44f, 0.43f, 0.95f, 0.8f, 1.5f, 1.08f)
                verticalLineTo(14f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveTo(4.56f, 17f)
                arcToRelative(2f, 2f, 0f, false, false, 1.94f, 1.5f)
                horizontalLineToRelative(9f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineToRelative(-5f)
                arcTo(2f, 2f, 0f, false, false, 18f, 7.56f)
                verticalLineToRelative(6.94f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(4.56f)
                close()
                moveToRelative(2.5f, 2.5f)
                arcTo(2f, 2f, 0f, false, false, 9f, 21f)
                horizontalLineToRelative(7.25f)
                arcTo(5.75f, 5.75f, 0f, false, false, 22f, 15.25f)
                verticalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, false, -1.5f, -1.94f)
                verticalLineToRelative(5.19f)
                curveToRelative(0f, 2.35f, -1.9f, 4.25f, -4.25f, 4.25f)
                horizontalLineTo(7.06f)
                close()
            }
        }.build()
        return _StackAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _StackAdd24: ImageVector? = null
