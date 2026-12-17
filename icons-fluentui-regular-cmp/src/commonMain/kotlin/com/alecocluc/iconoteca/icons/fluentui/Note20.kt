package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Note20: ImageVector
    get() {
        if (_Note20 != null) {
            return _Note20!!
        }
        _Note20 = ImageVector.Builder(
            name = "Note20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 2.82f)
                verticalLineToRelative(4.56f)
                arcToRelative(2f, 2f, 0f, false, true, -0.47f, 1.28f)
                lineToRelative(-0.12f, 0.13f)
                lineToRelative(-4.62f, 4.62f)
                arcToRelative(2f, 2f, 0f, false, true, -1.24f, 0.58f)
                lineToRelative(-0.17f, 0.01f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -2.82f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 2.82f, -3f)
                horizontalLineTo(14f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 1.85f)
                verticalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, false, 1.85f, 2f)
                horizontalLineTo(10f)
                verticalLineToRelative(-3f)
                arcToRelative(3f, 3f, 0f, false, true, 2.82f, -3f)
                horizontalLineTo(16f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -1.85f, -2f)
                horizontalLineTo(14f)
                close()
                moveToRelative(1.78f, 7f)
                horizontalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 1.85f)
                verticalLineTo(15.78f)
                lineToRelative(0.09f, -0.07f)
                lineToRelative(4.62f, -4.62f)
                arcToRelative(1f, 1f, 0f, false, false, 0.07f, -0.09f)
                close()
            }
        }.build()
        return _Note20!!
    }

@Suppress("ObjectPropertyName")
private var _Note20: ImageVector? = null
