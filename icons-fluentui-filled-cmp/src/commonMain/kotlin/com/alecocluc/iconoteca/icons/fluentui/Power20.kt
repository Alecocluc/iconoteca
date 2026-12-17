package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Power20: ImageVector
    get() {
        if (_Power20 != null) {
            return _Power20!!
        }
        _Power20 = ImageVector.Builder(
            name = "Power20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.75f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(3f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.76f, 1.3f)
                arcTo(6f, 6f, 0f, true, true, 7f, 5.3f)
                arcTo(0.75f, 0.75f, 0f, true, false, 6.25f, 4f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 7.5f, 0f)
                close()
            }
        }.build()
        return _Power20!!
    }

@Suppress("ObjectPropertyName")
private var _Power20: ImageVector? = null
