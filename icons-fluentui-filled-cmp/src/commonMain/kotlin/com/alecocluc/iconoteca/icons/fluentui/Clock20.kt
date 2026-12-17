package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Clock20: ImageVector
    get() {
        if (_Clock20 != null) {
            return _Clock20!!
        }
        _Clock20 = ImageVector.Builder(
            name = "Clock20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
                moveToRelative(-0.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(5.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, 0.41f)
                horizontalLineToRelative(3.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.09f, -1f)
                horizontalLineTo(10f)
                verticalLineTo(5.41f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9.5f, 5f)
                close()
            }
        }.build()
        return _Clock20!!
    }

@Suppress("ObjectPropertyName")
private var _Clock20: ImageVector? = null
