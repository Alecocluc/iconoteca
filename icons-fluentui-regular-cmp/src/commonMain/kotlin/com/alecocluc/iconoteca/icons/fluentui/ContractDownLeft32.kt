package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ContractDownLeft32: ImageVector
    get() {
        if (_ContractDownLeft32 != null) {
            return _ContractDownLeft32!!
        }
        _ContractDownLeft32 = ImageVector.Builder(
            name = "ContractDownLeft32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 7.5f)
                verticalLineTo(16f)
                horizontalLineToRelative(7.23f)
                arcTo(3.77f, 3.77f, 0f, false, true, 16f, 19.77f)
                verticalLineTo(27f)
                horizontalLineToRelative(8.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(19f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(5.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineTo(13f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 7.5f)
                close()
                moveTo(5f, 18f)
                verticalLineToRelative(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 27f)
                horizontalLineTo(14f)
                verticalLineToRelative(-7.23f)
                curveToRelative(0f, -0.98f, -0.8f, -1.77f, -1.77f, -1.77f)
                horizontalLineTo(5f)
                close()
                moveToRelative(16.41f, -6f)
                horizontalLineTo(28f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(6.59f)
                lineToRelative(7.3f, -7.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.42f)
                lineTo(21.42f, 12f)
                close()
            }
        }.build()
        return _ContractDownLeft32!!
    }

@Suppress("ObjectPropertyName")
private var _ContractDownLeft32: ImageVector? = null
