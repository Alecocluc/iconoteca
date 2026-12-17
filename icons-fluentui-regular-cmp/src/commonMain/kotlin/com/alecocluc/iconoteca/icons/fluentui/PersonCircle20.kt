package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonCircle20: ImageVector
    get() {
        if (_PersonCircle20 != null) {
            return _PersonCircle20!!
        }
        _PersonCircle20 = ImageVector.Builder(
            name = "PersonCircle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 7f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(-0.5f, 3f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                curveToRelative(0f, 1.12f, -0.46f, 2.01f, -1.21f, 2.61f)
                curveToRelative(-0.74f, 0.6f, -1.74f, 0.89f, -2.79f, 0.89f)
                arcToRelative(4.43f, 4.43f, 0f, false, true, -2.79f, -0.89f)
                arcTo(3.25f, 3.25f, 0f, false, true, 6f, 11.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                close()
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-7f, 8f)
                arcToRelative(7f, 7f, 0f, true, true, 14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, -14f, 0f)
                close()
            }
        }.build()
        return _PersonCircle20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCircle20: ImageVector? = null
