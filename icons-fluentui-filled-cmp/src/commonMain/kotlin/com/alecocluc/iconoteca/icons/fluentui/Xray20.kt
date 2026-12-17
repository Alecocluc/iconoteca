package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Xray20: ImageVector
    get() {
        if (_Xray20 != null) {
            return _Xray20!!
        }
        _Xray20 = ImageVector.Builder(
            name = "Xray20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 13.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
                moveTo(7.5f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveTo(3f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 2f)
                horizontalLineToRelative(8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 16f, 4.5f)
                verticalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 15.5f)
                verticalLineToRelative(-11f)
                close()
                moveToRelative(7f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(6f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(9f)
                verticalLineToRelative(1f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(9f)
                verticalLineToRelative(1f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(9f)
                verticalLineToRelative(1f)
                horizontalLineTo(7.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 1.41f, 1f)
                horizontalLineToRelative(1.18f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 1.41f, -1f)
                horizontalLineTo(10f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(10f)
                verticalLineTo(9f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(10f)
                verticalLineTo(7f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(10f)
                verticalLineToRelative(-0.5f)
                close()
            }
        }.build()
        return _Xray20!!
    }

@Suppress("ObjectPropertyName")
private var _Xray20: ImageVector? = null
