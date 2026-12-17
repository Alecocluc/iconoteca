package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Note20: ImageVector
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
                verticalLineTo(10f)
                horizontalLineToRelative(-4.18f)
                arcToRelative(3f, 3f, 0f, false, false, -2.81f, 2.82f)
                lineTo(10f, 13f)
                verticalLineToRelative(4f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -2.82f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 2.82f, -3f)
                horizontalLineTo(14f)
                close()
                moveToRelative(2.9f, 8f)
                arcToRelative(2f, 2f, 0f, false, true, -0.36f, 0.65f)
                lineToRelative(-0.13f, 0.14f)
                lineToRelative(-4.62f, 4.62f)
                arcToRelative(2f, 2f, 0f, false, true, -0.79f, 0.5f)
                verticalLineTo(12.84f)
                arcToRelative(2f, 2f, 0f, false, true, 1.84f, -1.84f)
                lineTo(13f, 11f)
                horizontalLineToRelative(3.9f)
                close()
            }
        }.build()
        return _Note20!!
    }

@Suppress("ObjectPropertyName")
private var _Note20: ImageVector? = null
