package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Couch32: ImageVector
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
                moveTo(9f, 6f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(1.26f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -3f, 4.24f)
                verticalLineTo(20f)
                arcToRelative(4f, 4f, 0f, false, false, 3f, 3.87f)
                verticalLineTo(26f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-2.13f)
                arcTo(4f, 4f, 0f, false, false, 30f, 20f)
                verticalLineToRelative(-4.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -3f, -4.24f)
                verticalLineTo(10f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(9f)
                close()
                moveToRelative(17f, 16f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineToRelative(0.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineTo(20f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                close()
                moveToRelative(-1f, -10.97f)
                arcTo(4.5f, 4.5f, 0f, false, false, 21.03f, 15f)
                horizontalLineTo(10.97f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7f, 11.03f)
                verticalLineTo(10f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(1.03f)
                close()
            }
        }.build()
        return _Couch32!!
    }

@Suppress("ObjectPropertyName")
private var _Couch32: ImageVector? = null
