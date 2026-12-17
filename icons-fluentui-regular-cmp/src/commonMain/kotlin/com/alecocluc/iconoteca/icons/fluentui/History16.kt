package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.History16: ImageVector
    get() {
        if (_History16 != null) {
            return _History16!!
        }
        _History16 = ImageVector.Builder(
            name = "History16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 3f)
                arcToRelative(5f, 5f, 0f, true, true, -4.98f, 5.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0.08f)
                arcToRelative(6f, 6f, 0f, true, false, 1.48f, -4.5f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(4f)
                arcToRelative(5f, 5f, 0f, false, true, 4f, -2f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(8f)
                verticalLineTo(5.5f)
                close()
            }
        }.build()
        return _History16!!
    }

@Suppress("ObjectPropertyName")
private var _History16: ImageVector? = null
