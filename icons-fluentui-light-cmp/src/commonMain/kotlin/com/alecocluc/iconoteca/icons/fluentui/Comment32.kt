package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Comment32: ImageVector
    get() {
        if (_Comment32 != null) {
            return _Comment32!!
        }
        _Comment32 = ImageVector.Builder(
            name = "Comment32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 3f)
                horizontalLineToRelative(19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 30f, 7.5f)
                verticalLineToRelative(12f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-7.62f)
                lineToRelative(-6.62f, 5.62f)
                arcTo(1.98f, 1.98f, 0f, false, true, 8f, 28.1f)
                verticalLineTo(24f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 19.5f)
                verticalLineToRelative(-12f)
                close()
                moveTo(6.5f, 4f)
                arcTo(3.5f, 3.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(12f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.5f, 23f)
                horizontalLineToRelative(2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4.6f)
                arcToRelative(0.98f, 0.98f, 0f, false, false, 1.61f, 0.75f)
                lineToRelative(6.77f, -5.73f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.32f, -0.12f)
                horizontalLineToRelative(7.8f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-12f)
                arcTo(3.5f, 3.5f, 0f, false, false, 25.5f, 4f)
                horizontalLineToRelative(-19f)
                close()
            }
        }.build()
        return _Comment32!!
    }

@Suppress("ObjectPropertyName")
private var _Comment32: ImageVector? = null
