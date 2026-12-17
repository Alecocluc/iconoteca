package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CursorProhibited20: ImageVector
    get() {
        if (_CursorProhibited20 != null) {
            return _CursorProhibited20!!
        }
        _CursorProhibited20 = ImageVector.Builder(
            name = "CursorProhibited20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(1f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 5.6f, -2.8f)
                lineToRelative(-4.9f, 4.9f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, -0.7f, -2.1f)
                close()
                moveTo(14.5f, 9f)
                curveToRelative(-0.79f, 0f, -1.51f, -0.26f, -2.1f, -0.7f)
                lineToRelative(4.9f, -4.9f)
                arcTo(3.5f, 3.5f, 0f, false, true, 14.5f, 9f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -5.38f, -6.66f)
                lineTo(6.64f, 2.29f)
                arcTo(1f, 1f, 0f, false, false, 5f, 3.06f)
                verticalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, false, false, 1.76f, 0.65f)
                lineToRelative(3.52f, -4.07f)
                curveToRelative(0.28f, -0.33f, 0.7f, -0.52f, 1.13f, -0.52f)
                horizontalLineToRelative(5.6f)
                arcToRelative(1f, 1f, 0f, false, false, 0.63f, -1.77f)
                lineToRelative(-0.97f, -0.8f)
                curveToRelative(-0.66f, 0.3f, -1.4f, 0.45f, -2.17f, 0.45f)
                close()
            }
        }.build()
        return _CursorProhibited20!!
    }

@Suppress("ObjectPropertyName")
private var _CursorProhibited20: ImageVector? = null
