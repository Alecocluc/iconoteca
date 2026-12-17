package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LinkAdd24: ImageVector
    get() {
        if (_LinkAdd24 != null) {
            return _LinkAdd24!!
        }
        _LinkAdd24 = ImageVector.Builder(
            name = "LinkAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, -0.18f, 6f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(7f)
                arcToRelative(5f, 5f, 0f, false, true, -0.22f, -10f)
                horizontalLineTo(9f)
                close()
                moveToRelative(8f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, 4.43f, 7.32f)
                arcToRelative(6.48f, 6.48f, 0f, false, false, -1.76f, -0.95f)
                arcTo(3f, 3f, 0f, false, false, 17.17f, 7f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(17f)
                close()
                moveTo(7f, 9f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(7f)
                close()
                moveToRelative(16f, 8.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveToRelative(-5f, 0.5f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(18f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(17f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineTo(17f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(18f)
                close()
            }
        }.build()
        return _LinkAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _LinkAdd24: ImageVector? = null
