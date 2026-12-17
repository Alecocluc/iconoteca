package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Star12: ImageVector
    get() {
        if (_Star12 != null) {
            return _Star12!!
        }
        _Star12 = ImageVector.Builder(
            name = "Star12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.28f, 1.55f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 1.44f, 0f)
                lineTo(7.83f, 3.8f)
                lineToRelative(2.49f, 0.36f)
                curveToRelative(0.65f, 0.1f, 0.91f, 0.9f, 0.44f, 1.36f)
                lineToRelative(-1.8f, 1.76f)
                lineToRelative(0.43f, 2.47f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, -1.17f, 0.85f)
                lineTo(6f, 9.43f)
                lineTo(3.78f, 10.6f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, -1.16f, -0.85f)
                lineToRelative(0.42f, -2.47f)
                lineToRelative(-1.8f, -1.76f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0.45f, -1.36f)
                lineToRelative(2.48f, -0.36f)
                lineToRelative(1.11f, -2.25f)
                close()
            }
        }.build()
        return _Star12!!
    }

@Suppress("ObjectPropertyName")
private var _Star12: ImageVector? = null
