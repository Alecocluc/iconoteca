package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Sparkle12: ImageVector
    get() {
        if (_Sparkle12 != null) {
            return _Sparkle12!!
        }
        _Sparkle12 = ImageVector.Builder(
            name = "Sparkle12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.9f, 6.33f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 1.2f, 0f)
                lineToRelative(0.05f, 0.1f)
                lineToRelative(0.25f, 0.62f)
                curveToRelative(0.1f, 0.25f, 0.3f, 0.45f, 0.55f, 0.55f)
                lineToRelative(0.62f, 0.25f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 0f, 1.3f)
                lineToRelative(-0.62f, 0.25f)
                arcToRelative(1f, 1f, 0f, false, false, -0.55f, 0.55f)
                lineToRelative(-0.25f, 0.62f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, -1.3f, 0f)
                lineToRelative(-0.25f, -0.62f)
                arcToRelative(1f, 1f, 0f, false, false, -0.55f, -0.55f)
                lineToRelative(-0.62f, -0.25f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 0f, -1.3f)
                lineToRelative(0.62f, -0.25f)
                arcToRelative(1f, 1f, 0f, false, false, 0.55f, -0.55f)
                lineToRelative(0.25f, -0.62f)
                lineToRelative(0.05f, -0.1f)
                close()
                moveTo(3.82f, 1.38f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 1.42f, 0.12f)
                lineToRelative(0.5f, 1.21f)
                curveToRelative(0.1f, 0.25f, 0.3f, 0.45f, 0.55f, 0.55f)
                lineToRelative(1.21f, 0.5f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0f, 1.48f)
                lineToRelative(-1.21f, 0.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.55f, 0.55f)
                lineToRelative(-0.5f, 1.21f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, -1.48f, 0f)
                lineToRelative(-0.5f, -1.21f)
                arcToRelative(1f, 1f, 0f, false, false, -0.55f, -0.55f)
                lineToRelative(-1.21f, -0.5f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0f, -1.48f)
                lineToRelative(1.21f, -0.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0.55f, -0.55f)
                lineToRelative(0.5f, -1.21f)
                lineToRelative(0.06f, -0.12f)
                close()
            }
        }.build()
        return _Sparkle12!!
    }

@Suppress("ObjectPropertyName")
private var _Sparkle12: ImageVector? = null
