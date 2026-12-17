package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationTargetSquare32: ImageVector
    get() {
        if (_LocationTargetSquare32 != null) {
            return _LocationTargetSquare32!!
        }
        _LocationTargetSquare32 = ImageVector.Builder(
            name = "LocationTargetSquare32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                close()
                moveTo(16f, 8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1.08f)
                arcTo(6f, 6f, 0f, false, false, 10.08f, 15f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(1.08f)
                arcTo(6f, 6f, 0f, false, false, 15f, 21.92f)
                verticalLineTo(23f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-1.08f)
                arcTo(6f, 6f, 0f, false, false, 21.92f, 17f)
                horizontalLineTo(23f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-1.08f)
                arcTo(6f, 6f, 0f, false, false, 17f, 10.08f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveToRelative(0f, 4f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(0f, 6f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                close()
            }
        }.build()
        return _LocationTargetSquare32!!
    }

@Suppress("ObjectPropertyName")
private var _LocationTargetSquare32: ImageVector? = null
