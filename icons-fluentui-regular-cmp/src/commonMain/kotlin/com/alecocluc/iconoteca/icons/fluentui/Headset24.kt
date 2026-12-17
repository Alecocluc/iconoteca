package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Headset24: ImageVector
    get() {
        if (_Headset24 != null) {
            return _Headset24!!
        }
        _Headset24 = ImageVector.Builder(
            name = "Headset24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(5.5f, -8.5f)
                verticalLineTo(9f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                verticalLineToRelative(1f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(0.25f)
                curveToRelative(0f, 1.2f, 0.93f, 2.17f, 2.1f, 2.24f)
                lineToRelative(0.15f, 0.01f)
                horizontalLineToRelative(1.13f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 0f, 1.5f)
                horizontalLineTo(8.75f)
                curveToRelative(-2f, 0f, -3.64f, -1.57f, -3.74f, -3.55f)
                lineToRelative(-0.01f, -0.2f)
                verticalLineTo(9f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -1.85f, 2f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.88f)
                verticalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, 0.88f, -1f)
                horizontalLineToRelative(2.62f)
                close()
                moveToRelative(-9f, 1.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(9f, 0f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                horizontalLineTo(17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.41f)
                verticalLineTo(11.5f)
                close()
            }
        }.build()
        return _Headset24!!
    }

@Suppress("ObjectPropertyName")
private var _Headset24: ImageVector? = null
