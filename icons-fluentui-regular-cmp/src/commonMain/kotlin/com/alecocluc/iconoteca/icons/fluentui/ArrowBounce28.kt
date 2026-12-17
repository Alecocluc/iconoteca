package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowBounce28: ImageVector
    get() {
        if (_ArrowBounce28 != null) {
            return _ArrowBounce28!!
        }
        _ArrowBounce28 = ImageVector.Builder(
            name = "ArrowBounce28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(4.62f)
                lineTo(15f, 18.46f)
                lineToRelative(9.73f, -9.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.04f, 1.08f)
                lineToRelative(-10.25f, 9.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.04f, 0f)
                lineTo(3.5f, 9.51f)
                verticalLineToRelative(6.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-8.5f)
                close()
            }
        }.build()
        return _ArrowBounce28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBounce28: ImageVector? = null
