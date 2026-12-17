package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Send16: ImageVector
    get() {
        if (_Send16 != null) {
            return _Send16!!
        }
        _Send16 = ImageVector.Builder(
            name = "Send16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.72f, 1.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.71f, 0.55f)
                lineToRelative(1.4f, 4.85f)
                curveToRelative(0.06f, 0.18f, 0.21f, 0.32f, 0.4f, 0.35f)
                lineToRelative(5.69f, 0.95f)
                curveToRelative(0.27f, 0.06f, 0.27f, 0.44f, 0f, 0.5f)
                lineToRelative(-5.69f, 0.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.35f)
                lineToRelative(-1.4f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, 0.55f)
                lineToRelative(13f, -6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.9f)
                lineToRelative(-13f, -6.5f)
                close()
            }
        }.build()
        return _Send16!!
    }

@Suppress("ObjectPropertyName")
private var _Send16: ImageVector? = null
