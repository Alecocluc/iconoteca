package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ContractDownLeft16: ImageVector
    get() {
        if (_ContractDownLeft16 != null) {
            return _ContractDownLeft16!!
        }
        _ContractDownLeft16 = ImageVector.Builder(
            name = "ContractDownLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 4.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(2.23f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(9.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2.23f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(8f)
                verticalLineTo(9.77f)
                curveTo(8f, 8.79f, 7.2f, 8f, 6.23f, 8f)
                horizontalLineTo(3f)
                verticalLineTo(4.5f)
                close()
                moveTo(3f, 9f)
                horizontalLineToRelative(3.23f)
                curveToRelative(0.43f, 0f, 0.77f, 0.34f, 0.77f, 0.77f)
                verticalLineTo(13f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineTo(9f)
                close()
                moveToRelative(7.7f, -3f)
                horizontalLineToRelative(2.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(9.52f)
                arcTo(0.5f, 0.5f, 0f, false, true, 9f, 6.5f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2.8f)
                lineToRelative(3.15f, -3.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(10.71f, 6f)
                close()
            }
        }.build()
        return _ContractDownLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _ContractDownLeft16: ImageVector? = null
