package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HomeCheckmark16: ImageVector
    get() {
        if (_HomeCheckmark16 != null) {
            return _HomeCheckmark16!!
        }
        _HomeCheckmark16 = ImageVector.Builder(
            name = "HomeCheckmark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.69f, 1.27f)
                arcToRelative(1f, 1f, 0f, false, false, -1.38f, 0f)
                lineTo(2.47f, 5.85f)
                curveToRelative(-0.3f, 0.28f, -0.47f, 0.68f, -0.47f, 1.09f)
                verticalLineToRelative(5.56f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(6.94f)
                curveToRelative(0f, -0.41f, -0.17f, -0.8f, -0.47f, -1.1f)
                lineTo(8.7f, 1.28f)
                close()
                moveToRelative(2.16f, 5.38f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.52f, 0f, 0.71f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(7f, 9.8f)
                lineToRelative(3.15f, -3.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _HomeCheckmark16!!
    }

@Suppress("ObjectPropertyName")
private var _HomeCheckmark16: ImageVector? = null
