package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SportSoccer16: ImageVector
    get() {
        if (_SportSoccer16 != null) {
            return _SportSoccer16!!
        }
        _SportSoccer16 = ImageVector.Builder(
            name = "SportSoccer16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.5f, 8f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -13f, 0f)
                close()
                moveToRelative(4.14f, -4.97f)
                curveToRelative(-0.73f, 0.35f, -1.37f, 0.85f, -1.89f, 1.47f)
                lineToRelative(0.65f, 2.1f)
                lineToRelative(1f, 0.34f)
                lineToRelative(2.1f, -1.59f)
                verticalLineTo(4.27f)
                lineTo(5.64f, 3.03f)
                close()
                moveToRelative(-3.1f, 5.6f)
                curveToRelative(0.1f, 0.87f, 0.4f, 1.67f, 0.85f, 2.37f)
                horizontalLineToRelative(1.9f)
                lineToRelative(0.64f, -0.63f)
                lineTo(5.1f, 7.9f)
                lineToRelative(-1.02f, -0.35f)
                lineToRelative(-1.54f, 1.08f)
                close()
                moveToRelative(4.35f, 4.76f)
                arcToRelative(5.53f, 5.53f, 0f, false, false, 2.22f, 0f)
                lineToRelative(0.8f, -1.78f)
                lineToRelative(-0.62f, -0.61f)
                horizontalLineTo(6.71f)
                lineToRelative(-0.61f, 0.61f)
                lineToRelative(0.79f, 1.78f)
                close()
                moveTo(12.6f, 11f)
                curveToRelative(0.44f, -0.67f, 0.74f, -1.45f, 0.84f, -2.28f)
                lineToRelative(-1.54f, -1.16f)
                lineToRelative(-1.01f, 0.34f)
                lineToRelative(-0.83f, 2.46f)
                lineToRelative(0.64f, 0.64f)
                horizontalLineToRelative(1.9f)
                close()
                moveToRelative(-0.38f, -6.51f)
                arcToRelative(5.52f, 5.52f, 0f, false, false, -1.87f, -1.46f)
                lineTo(8.5f, 4.27f)
                verticalLineToRelative(1.08f)
                lineToRelative(2.1f, 1.6f)
                lineToRelative(1f, -0.34f)
                lineToRelative(0.63f, -2.12f)
                close()
            }
        }.build()
        return _SportSoccer16!!
    }

@Suppress("ObjectPropertyName")
private var _SportSoccer16: ImageVector? = null
