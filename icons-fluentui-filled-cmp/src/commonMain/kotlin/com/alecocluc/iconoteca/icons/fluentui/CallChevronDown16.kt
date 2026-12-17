package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallChevronDown16: ImageVector
    get() {
        if (_CallChevronDown16 != null) {
            return _CallChevronDown16!!
        }
        _CallChevronDown16 = ImageVector.Builder(
            name = "CallChevronDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.54f, 1.48f)
                curveToRelative(0.96f, -0.3f, 2f, 0.21f, 2.35f, 1.16f)
                lineToRelative(0.46f, 1.22f)
                arcToRelative(2f, 2f, 0f, false, true, -0.52f, 2.18f)
                lineToRelative(-1.08f, 0.98f)
                arcToRelative(6.6f, 6.6f, 0f, false, false, 0.6f, 1.42f)
                arcToRelative(6.27f, 6.27f, 0f, false, false, 0.93f, 1.23f)
                lineToRelative(1.39f, -0.44f)
                arcToRelative(2f, 2f, 0f, false, true, 2.14f, 0.64f)
                lineToRelative(0.84f, 1.02f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, -0.17f, 2.6f)
                curveToRelative(-1.32f, 1.22f, -3.37f, 1.55f, -4.8f, 0.24f)
                arcTo(15.9f, 15.9f, 0f, false, true, 1.91f, 5.5f)
                curveTo(1.5f, 3.6f, 2.8f, 2f, 4.54f, 1.48f)
                close()
                moveToRelative(9.6f, 1.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.71f, 0.7f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(12f, 5.29f)
                lineToRelative(2.15f, -2.14f)
                close()
            }
        }.build()
        return _CallChevronDown16!!
    }

@Suppress("ObjectPropertyName")
private var _CallChevronDown16: ImageVector? = null
