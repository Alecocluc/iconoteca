package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.KeyboardTab20: ImageVector
    get() {
        if (_KeyboardTab20 != null) {
            return _KeyboardTab20!!
        }
        _KeyboardTab20 = ImageVector.Builder(
            name = "KeyboardTab20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(4.75f)
                close()
                moveToRelative(-8.47f, -0.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(3.97f, 3.97f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.69f)
                lineToRelative(-3.97f, 3.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(5.25f, -5.25f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineTo(8.53f, 4.22f)
                close()
            }
        }.build()
        return _KeyboardTab20!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardTab20: ImageVector? = null
