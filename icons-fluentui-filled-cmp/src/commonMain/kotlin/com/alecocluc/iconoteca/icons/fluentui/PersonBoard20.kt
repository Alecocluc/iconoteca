package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonBoard20: ImageVector
    get() {
        if (_PersonBoard20 != null) {
            return _PersonBoard20!!
        }
        _PersonBoard20 = ImageVector.Builder(
            name = "PersonBoard20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(4.75f, 3.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, -3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 3.5f, 0f)
                close()
                moveToRelative(1.75f, 4f)
                curveToRelative(0f, 0.59f, -0.15f, 2.5f, -3.5f, 2.5f)
                curveToRelative(-3.36f, 0f, -3.5f, -1.93f, -3.5f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
                moveTo(5.76f, 16f)
                arcTo(3f, 3f, 0f, false, false, 8f, 17f)
                horizontalLineToRelative(4.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, false, -1f, -2.24f)
                verticalLineToRelative(6.74f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineTo(5.76f)
                close()
            }
        }.build()
        return _PersonBoard20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonBoard20: ImageVector? = null
