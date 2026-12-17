package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonDelete16: ImageVector
    get() {
        if (_PersonDelete16 != null) {
            return _PersonDelete16!!
        }
        _PersonDelete16 = ImageVector.Builder(
            name = "PersonDelete16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 9f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.97f, -1.86f, 4f, -5f, 4f)
                curveToRelative(-3.14f, 0f, -5f, -2.03f, -5f, -4f)
                verticalLineToRelative(-0.5f)
                curveTo(1f, 9.67f, 1.67f, 9f, 2.5f, 9f)
                horizontalLineToRelative(7f)
                close()
                moveTo(6f, 2.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 6f, 8f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveToRelative(4.78f, -1.41f)
                lineToRelative(0.07f, 0.06f)
                lineToRelative(1.65f, 1.64f)
                lineToRelative(1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(13.21f, 3.5f)
                lineToRelative(1.64f, 1.65f)
                curveToRelative(0.18f, 0.17f, 0.2f, 0.44f, 0.06f, 0.63f)
                lineToRelative(-0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, 0.06f)
                lineToRelative(-0.07f, -0.06f)
                lineToRelative(-1.65f, -1.64f)
                lineToRelative(-1.65f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(1.64f, -1.65f)
                lineToRelative(-1.64f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.06f, -0.63f)
                lineToRelative(0.06f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.56f, -0.1f)
                lineToRelative(0.07f, 0.04f)
                close()
            }
        }.build()
        return _PersonDelete16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonDelete16: ImageVector? = null
