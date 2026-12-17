package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallChevronDown32: ImageVector
    get() {
        if (_CallChevronDown32 != null) {
            return _CallChevronDown32!!
        }
        _CallChevronDown32 = ImageVector.Builder(
            name = "CallChevronDown32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.07f, 2.96f)
                curveToRelative(1.94f, -0.6f, 4f, 0.42f, 4.71f, 2.32f)
                lineToRelative(0.92f, 2.45f)
                arcToRelative(4f, 4f, 0f, false, true, -1.04f, 4.35f)
                lineToRelative(-2.15f, 1.97f)
                arcToRelative(13.32f, 13.32f, 0f, false, false, 1.18f, 2.84f)
                arcToRelative(12.53f, 12.53f, 0f, false, false, 1.88f, 2.44f)
                lineToRelative(2.77f, -0.87f)
                arcToRelative(4f, 4f, 0f, false, true, 4.3f, 1.27f)
                lineToRelative(1.67f, 2.05f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, -0.34f, 5.19f)
                curveToRelative(-2.64f, 2.46f, -6.74f, 3.1f, -9.6f, 0.5f)
                arcToRelative(31.8f, 31.8f, 0f, false, true, -9.55f, -16.48f)
                curveTo(3f, 7.19f, 5.64f, 4f, 9.07f, 2.96f)
                close()
                moveTo(28.3f, 7.29f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 1.42f)
                lineToRelative(-5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 0f)
                lineToRelative(-5f, -5f)
                arcToRelative(1f, 1f, 0f, true, true, 1.42f, -1.42f)
                lineTo(24f, 11.6f)
                lineToRelative(4.3f, -4.3f)
                close()
            }
        }.build()
        return _CallChevronDown32!!
    }

@Suppress("ObjectPropertyName")
private var _CallChevronDown32: ImageVector? = null
