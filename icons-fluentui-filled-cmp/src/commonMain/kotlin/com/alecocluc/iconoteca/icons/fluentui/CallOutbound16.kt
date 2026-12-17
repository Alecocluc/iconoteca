package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallOutbound16: ImageVector
    get() {
        if (_CallOutbound16 != null) {
            return _CallOutbound16!!
        }
        _CallOutbound16 = ImageVector.Builder(
            name = "CallOutbound16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.8f)
                lineTo(9.14f, 6.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineTo(13f, 3.71f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(6.57f, 3f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.2f, -0.88f)
                lineToRelative(-0.26f, 0.1f)
                arcToRelative(3.1f, 3.1f, 0f, false, false, -2.07f, 3.34f)
                curveToRelative(0.2f, 1.32f, 0.65f, 3.07f, 1.59f, 4.55f)
                arcToRelative(14.36f, 14.36f, 0f, false, false, 2.92f, 3.2f)
                curveToRelative(1.25f, 1.05f, 3f, 0.82f, 4.13f, -0.24f)
                lineToRelative(0.3f, -0.28f)
                curveToRelative(0.7f, -0.66f, 0.73f, -1.78f, 0.06f, -2.48f)
                lineToRelative(-0.78f, -0.81f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.46f, -0.41f)
                lineToRelative(-1.88f, 0.49f)
                arcToRelative(4.67f, 4.67f, 0f, false, true, -1.35f, -2.29f)
                lineTo(6.9f, 5.85f)
                curveToRelative(0.41f, -0.45f, 0.5f, -1.1f, 0.25f, -1.65f)
                lineTo(6.57f, 3f)
                close()
            }
        }.build()
        return _CallOutbound16!!
    }

@Suppress("ObjectPropertyName")
private var _CallOutbound16: ImageVector? = null
