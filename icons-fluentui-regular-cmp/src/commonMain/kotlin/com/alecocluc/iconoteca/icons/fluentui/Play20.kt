package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Play20: ImageVector
    get() {
        if (_Play20 != null) {
            return _Play20!!
        }
        _Play20 = ImageVector.Builder(
            name = "Play20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.22f, 8.69f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.62f)
                lineToRelative(-10f, 5.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 15.5f)
                verticalLineToRelative(-11f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7.22f, 3.2f)
                lineToRelative(10f, 5.5f)
                close()
                moveToRelative(-0.48f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.88f)
                lineToRelative(-10f, -5.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 6f, 4.5f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.38f, 0.4f, 0.62f, 0.74f, 0.44f)
                lineToRelative(10f, -5.5f)
                close()
            }
        }.build()
        return _Play20!!
    }

@Suppress("ObjectPropertyName")
private var _Play20: ImageVector? = null
