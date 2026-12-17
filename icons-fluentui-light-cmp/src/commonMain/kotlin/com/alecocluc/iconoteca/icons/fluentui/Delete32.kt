package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Delete32: ImageVector
    get() {
        if (_Delete32 != null) {
            return _Delete32!!
        }
        _Delete32 = ImageVector.Builder(
            name = "Delete32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-11f)
                close()
                moveToRelative(4.5f, -0.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-11f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(2f, -5.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2.54f)
                lineToRelative(-1.63f, 17.9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.48f, 4.1f)
                horizontalLineToRelative(-7.7f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.48f, -4.1f)
                lineTo(6.04f, 8f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-0.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                close()
                moveToRelative(-8f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-0.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -7f, 0f)
                close()
                moveTo(7.05f, 8f)
                lineToRelative(1.62f, 17.82f)
                arcTo(3.5f, 3.5f, 0f, false, false, 12.15f, 29f)
                horizontalLineToRelative(7.7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.48f, -3.18f)
                lineTo(24.95f, 8f)
                horizontalLineTo(7.05f)
                close()
            }
        }.build()
        return _Delete32!!
    }

@Suppress("ObjectPropertyName")
private var _Delete32: ImageVector? = null
