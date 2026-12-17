package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Speaker020: ImageVector
    get() {
        if (_Speaker020 != null) {
            return _Speaker020!!
        }
        _Speaker020 = ImageVector.Builder(
            name = "Speaker020",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.68f, -0.73f)
                lineToRelative(-3.88f, 3.6f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6.1f, 6f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 6f, 2f, 6.67f, 2f, 7.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.34f, 0.13f)
                lineToRelative(3.88f, 3.6f)
                arcToRelative(1f, 1f, 0f, false, false, 1.68f, -0.74f)
                verticalLineTo(3.01f)
                close()
                moveTo(7.12f, 6.6f)
                lineTo(11f, 3f)
                verticalLineToRelative(14f)
                lineToRelative(-3.88f, -3.6f)
                arcTo(1.5f, 1.5f, 0f, false, false, 6.1f, 13f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2.6f)
                curveToRelative(0.38f, 0f, 0.75f, -0.14f, 1.02f, -0.4f)
                close()
            }
        }.build()
        return _Speaker020!!
    }

@Suppress("ObjectPropertyName")
private var _Speaker020: ImageVector? = null
