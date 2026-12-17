package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomeCheckmark20: ImageVector
    get() {
        if (_HomeCheckmark20 != null) {
            return _HomeCheckmark20!!
        }
        _HomeCheckmark20 = ImageVector.Builder(
            name = "HomeCheckmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.35f, 8.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(9f, 11.78f)
                lineToRelative(-1.65f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.71f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                close()
                moveTo(11f, 2.38f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2f, 0f)
                lineTo(3.5f, 7.33f)
                curveToRelative(-0.32f, 0.28f, -0.5f, 0.69f, -0.5f, 1.11f)
                verticalLineToRelative(7.06f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(8.44f)
                curveToRelative(0f, -0.42f, -0.18f, -0.83f, -0.5f, -1.11f)
                lineTo(11f, 2.38f)
                close()
                moveToRelative(-1.33f, 0.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.66f, 0f)
                lineToRelative(5.5f, 4.94f)
                curveToRelative(0.11f, 0.1f, 0.17f, 0.23f, 0.17f, 0.37f)
                verticalLineToRelative(7.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(8.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.17f, -0.37f)
                lineToRelative(5.5f, -4.94f)
                close()
            }
        }.build()
        return _HomeCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _HomeCheckmark20: ImageVector? = null
