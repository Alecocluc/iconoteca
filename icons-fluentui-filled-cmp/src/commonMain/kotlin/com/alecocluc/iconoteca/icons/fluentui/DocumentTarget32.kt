package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentTarget32: ImageVector
    get() {
        if (_DocumentTarget32 != null) {
            return _DocumentTarget32!!
        }
        _DocumentTarget32 = ImageVector.Builder(
            name = "DocumentTarget32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 2f)
                verticalLineToRelative(7f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(15f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(11.1f)
                arcToRelative(7.02f, 7.02f, 0f, false, false, 3.94f, -4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                arcTo(7.02f, 7.02f, 0f, false, false, 11f, 16.96f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                curveToRelative(-0.35f, 0.13f, -0.68f, 0.3f, -1f, 0.48f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(2f, 0.12f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6.88f)
                arcToRelative(3f, 3f, 0f, false, false, -0.76f, -1.3f)
                lineTo(20.3f, 2.89f)
                arcTo(3f, 3f, 0f, false, false, 19f, 2.12f)
                close()
                moveTo(9.5f, 17f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(1.1f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -4.4f, 4.4f)
                horizontalLineTo(2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(1.1f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 4.4f, 4.4f)
                verticalLineTo(30f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-1.1f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 4.4f, -4.4f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-1.1f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -4.4f, -4.4f)
                verticalLineTo(17f)
                close()
                moveTo(5f, 23.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _DocumentTarget32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentTarget32: ImageVector? = null
