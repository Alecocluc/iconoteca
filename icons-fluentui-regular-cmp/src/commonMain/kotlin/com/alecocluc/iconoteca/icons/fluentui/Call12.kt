package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Call12: ImageVector
    get() {
        if (_Call12 != null) {
            return _Call12!!
        }
        _Call12 = ImageVector.Builder(
            name = "Call12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.56f, 2.55f)
                arcToRelative(0.84f, 0.84f, 0f, false, false, -1.03f, -0.51f)
                curveToRelative(-0.97f, 0.3f, -1.65f, 1.13f, -1.5f, 2.1f)
                arcToRelative(8.66f, 8.66f, 0f, false, false, 3.14f, 5.48f)
                curveToRelative(0.76f, 0.61f, 1.82f, 0.45f, 2.56f, -0.25f)
                curveToRelative(0.33f, -0.3f, 0.36f, -0.82f, 0.08f, -1.16f)
                lineToRelative(-0.54f, -0.65f)
                arcToRelative(0.84f, 0.84f, 0f, false, false, -0.9f, -0.28f)
                lineToRelative(-1.24f, 0.4f)
                lineToRelative(-0.21f, -0.23f)
                arcToRelative(4.98f, 4.98f, 0f, false, true, -1.1f, -1.81f)
                arcToRelative(5.02f, 5.02f, 0f, false, true, -0.05f, -0.2f)
                lineToRelative(-0.09f, -0.3f)
                lineToRelative(0.95f, -0.87f)
                curveToRelative(0.26f, -0.23f, 0.35f, -0.6f, 0.22f, -0.93f)
                lineToRelative(-0.29f, -0.79f)
                close()
                moveTo(4.23f, 1.08f)
                curveToRelative(0.94f, -0.29f, 1.93f, 0.2f, 2.27f, 1.12f)
                lineToRelative(0.3f, 0.79f)
                curveToRelative(0.26f, 0.7f, 0.07f, 1.5f, -0.49f, 2.02f)
                lineToRelative(-0.49f, 0.45f)
                arcToRelative(3.64f, 3.64f, 0f, false, false, 0.61f, 1.07f)
                lineToRelative(0.63f, -0.2f)
                curveToRelative(0.72f, -0.23f, 1.51f, 0f, 1.99f, 0.6f)
                lineToRelative(0.53f, 0.65f)
                curveToRelative(0.62f, 0.75f, 0.55f, 1.85f, -0.16f, 2.52f)
                curveToRelative(-1f, 0.93f, -2.62f, 1.32f, -3.87f, 0.3f)
                arcTo(9.8f, 9.8f, 0f, false, true, 2.03f, 4.3f)
                curveToRelative(-0.24f, -1.6f, 0.9f, -2.8f, 2.2f, -3.2f)
                close()
            }
        }.build()
        return _Call12!!
    }

@Suppress("ObjectPropertyName")
private var _Call12: ImageVector? = null
