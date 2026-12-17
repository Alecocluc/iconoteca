package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Layer24: ImageVector
    get() {
        if (_Layer24 != null) {
            return _Layer24!!
        }
        _Layer24 = ImageVector.Builder(
            name = "Layer24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.03f, 12.2f)
                arcToRelative(2f, 2f, 0f, false, true, -0.58f, 0.59f)
                lineToRelative(-6.05f, 4.08f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.8f, 0f)
                lineTo(4.55f, 12.8f)
                arcToRelative(2f, 2f, 0f, false, true, -0.78f, -2.29f)
                lineToRelative(6.84f, 4.56f)
                curveToRelative(0.79f, 0.52f, 1.8f, 0.56f, 2.62f, 0.1f)
                lineToRelative(0.16f, -0.1f)
                lineToRelative(6.84f, -4.56f)
                arcToRelative(2f, 2f, 0f, false, true, -0.2f, 1.7f)
                close()
                moveToRelative(0.2f, 1.55f)
                arcToRelative(2f, 2f, 0f, false, true, -0.78f, 2.29f)
                lineToRelative(-6.05f, 4.08f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.8f, 0f)
                lineToRelative(-6.05f, -4.08f)
                arcToRelative(2f, 2f, 0f, false, true, -0.78f, -2.29f)
                lineToRelative(6.84f, 4.56f)
                curveToRelative(0.79f, 0.52f, 1.8f, 0.56f, 2.62f, 0.1f)
                lineToRelative(0.16f, -0.1f)
                lineToRelative(6.84f, -4.56f)
                close()
                moveTo(13.39f, 3.42f)
                lineToRelative(6.36f, 4.25f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.66f)
                lineToRelative(-6.36f, 4.25f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.78f, 0f)
                lineTo(4.25f, 9.33f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.66f)
                lineToRelative(6.36f, -4.25f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.78f, 0f)
                close()
                moveToRelative(-1.83f, 1.19f)
                lineToRelative(-0.11f, 0.06f)
                lineTo(5.7f, 8.5f)
                lineToRelative(5.74f, 3.83f)
                arcToRelative(1f, 1f, 0f, false, false, 0.99f, 0.06f)
                lineToRelative(0.11f, -0.06f)
                lineTo(18.3f, 8.5f)
                lineToRelative(-5.74f, -3.83f)
                arcToRelative(1f, 1f, 0f, false, false, -0.99f, -0.06f)
                close()
            }
        }.build()
        return _Layer24!!
    }

@Suppress("ObjectPropertyName")
private var _Layer24: ImageVector? = null
