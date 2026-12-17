package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.History32: ImageVector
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
                moveTo(16f, 5f)
                arcTo(11f, 11f, 0f, true, true, 5.04f, 15.08f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, -0.16f)
                arcTo(13f, 13f, 0f, true, false, 7f, 6.62f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(8.45f)
                curveToRelative(1.97f, -1.86f, 4.63f, -3f, 7.55f, -3f)
                close()
                moveToRelative(1f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-4f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _History32!!
    }

@Suppress("ObjectPropertyName")
private var _History32: ImageVector? = null
