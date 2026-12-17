package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.History48: ImageVector
    get() {
        if (_History48 != null) {
            return _History48!!
        }
        _History48 = ImageVector.Builder(
            name = "History48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 8.5f)
                arcTo(15.5f, 15.5f, 0f, true, true, 8.7f, 21.46f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.46f, -0.4f)
                arcToRelative(18f, 18f, 0f, true, false, 5.26f, -10f)
                verticalLineTo(8.24f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(6.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(12.6f)
                curveToRelative(2.83f, -3.08f, 6.9f, -5f, 11.4f, -5f)
                close()
                moveToRelative(1f, 5.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(7f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(25f)
                verticalLineToRelative(-8.75f)
                close()
            }
        }.build()
        return _History48!!
    }

@Suppress("ObjectPropertyName")
private var _History48: ImageVector? = null
