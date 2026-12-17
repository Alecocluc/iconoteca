package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallWarning20: ImageVector
    get() {
        if (_CallWarning20 != null) {
            return _CallWarning20!!
        }
        _CallWarning20 = ImageVector.Builder(
            name = "CallWarning20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.6f, 1.55f)
                lineToRelative(-3.5f, 7f)
                arcTo(1f, 1f, 0f, false, false, 10f, 10f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 0.9f, -1.45f)
                lineToRelative(-3.5f, -7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.8f, 0f)
                close()
                moveTo(14f, 3.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                close()
                moveTo(13.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
                moveTo(6.54f, 2.12f)
                arcToRelative(4.1f, 4.1f, 0f, false, false, -2.99f, 0.32f)
                arcToRelative(2.87f, 2.87f, 0f, false, false, -1.5f, 2.5f)
                curveToRelative(-0.06f, 1.8f, 0.36f, 4.22f, 2.02f, 7.06f)
                arcTo(16.28f, 16.28f, 0f, false, false, 9f, 17.48f)
                curveToRelative(0.94f, 0.63f, 1.99f, 0.65f, 2.88f, 0.24f)
                arcToRelative(3.9f, 3.9f, 0f, false, false, 1.96f, -2.22f)
                curveToRelative(0.2f, -0.5f, 0.15f, -1.06f, -0.12f, -1.53f)
                lineToRelative(-0.95f, -1.7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.07f, -1.12f)
                lineToRelative(-0.67f, 0.26f)
                curveToRelative(-0.32f, 0.12f, -0.62f, 0.06f, -0.79f, -0.1f)
                arcTo(4.32f, 4.32f, 0f, false, true, 7.1f, 9.19f)
                curveToRelative(-0.06f, -0.26f, 0.06f, -0.56f, 0.34f, -0.78f)
                lineToRelative(0.6f, -0.45f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.67f, -3.24f)
                lineToRelative(-0.97f, -1.7f)
                curveToRelative(-0.26f, -0.45f, -0.7f, -0.78f, -1.2f, -0.9f)
                close()
            }
        }.build()
        return _CallWarning20!!
    }

@Suppress("ObjectPropertyName")
private var _CallWarning20: ImageVector? = null
