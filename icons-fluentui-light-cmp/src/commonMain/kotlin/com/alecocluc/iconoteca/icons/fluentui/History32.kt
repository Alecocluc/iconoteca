package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.History32: ImageVector
    get() {
        if (_History32 != null) {
            return _History32!!
        }
        _History32 = ImageVector.Builder(
            name = "History32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 7.7f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6.25f)
                arcTo(11.98f, 11.98f, 0f, false, true, 28f, 16f)
                arcToRelative(12f, 12f, 0f, true, true, -23.92f, -1.42f)
                arcToRelative(0.52f, 0.52f, 0f, false, false, -0.5f, -0.58f)
                arcToRelative(0.48f, 0.48f, 0f, false, false, -0.49f, 0.42f)
                arcTo(13f, 13f, 0f, true, false, 6f, 7.7f)
                close()
                moveToRelative(9.5f, 0.3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(16f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _History32!!
    }

@Suppress("ObjectPropertyName")
private var _History32: ImageVector? = null
