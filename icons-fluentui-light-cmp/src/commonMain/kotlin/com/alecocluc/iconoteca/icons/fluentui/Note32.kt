package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Note32: ImageVector
    get() {
        if (_Note32 != null) {
            return _Note32!!
        }
        _Note32 = ImageVector.Builder(
            name = "Note32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(8.84f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 3.19f, -1.32f)
                lineToRelative(8.15f, -8.15f)
                arcTo(4.5f, 4.5f, 0f, false, false, 29f, 16.34f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineToRelative(-17f)
                close()
                moveTo(4f, 7.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 7.5f, 4f)
                horizontalLineToRelative(17f)
                arcTo(3.5f, 3.5f, 0f, false, true, 28f, 7.5f)
                verticalLineToRelative(8.84f)
                curveToRelative(0f, 0.23f, -0.02f, 0.45f, -0.06f, 0.66f)
                horizontalLineTo(21.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.5f)
                verticalLineToRelative(6.44f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -0.66f, 0.06f)
                horizontalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 4f, 24.5f)
                verticalLineToRelative(-17f)
                close()
                moveToRelative(14f, 20.08f)
                verticalLineTo(21.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, -3.5f)
                horizontalLineToRelative(6.08f)
                curveToRelative(-0.16f, 0.3f, -0.36f, 0.57f, -0.6f, 0.82f)
                lineToRelative(-8.16f, 8.15f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -0.82f, 0.61f)
                close()
            }
        }.build()
        return _Note32!!
    }

@Suppress("ObjectPropertyName")
private var _Note32: ImageVector? = null
