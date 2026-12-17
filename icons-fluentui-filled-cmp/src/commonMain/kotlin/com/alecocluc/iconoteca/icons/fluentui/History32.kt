package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.History32: ImageVector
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
                moveTo(16f, 5.5f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, -10.48f, 9.83f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, -0.16f)
                lineTo(3f, 16f)
                arcToRelative(13f, 13f, 0f, true, false, 4.5f, -9.84f)
                verticalLineTo(4.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(9.2f)
                curveToRelative(1.83f, -1.56f, 4.2f, -2.5f, 6.8f, -2.5f)
                close()
                moveToRelative(1f, 3.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(17f)
                verticalLineTo(9.25f)
                close()
            }
        }.build()
        return _History32!!
    }

@Suppress("ObjectPropertyName")
private var _History32: ImageVector? = null
