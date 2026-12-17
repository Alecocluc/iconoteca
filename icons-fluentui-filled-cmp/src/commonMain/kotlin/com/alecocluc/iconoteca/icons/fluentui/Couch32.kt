package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Couch32: ImageVector
    get() {
        if (_Couch32 != null) {
            return _Couch32!!
        }
        _Couch32 = ImageVector.Builder(
            name = "Couch32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 6f)
                horizontalLineTo(9f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(1.02f)
                lineToRelative(0.5f, -0.02f)
                arcToRelative(5f, 5f, 0f, false, true, 4.98f, 4.5f)
                horizontalLineToRelative(11.04f)
                arcTo(5f, 5f, 0f, false, true, 27f, 11.02f)
                verticalLineTo(10f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                close()
                moveToRelative(4f, 6.54f)
                arcTo(3.5f, 3.5f, 0f, false, false, 23f, 16f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -7f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, false, 3f, 3.87f)
                verticalLineTo(26f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-2.13f)
                arcTo(4f, 4f, 0f, false, false, 30f, 20f)
                verticalLineToRelative(-4f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3f, -3.46f)
                close()
            }
        }.build()
        return _Couch32!!
    }

@Suppress("ObjectPropertyName")
private var _Couch32: ImageVector? = null
