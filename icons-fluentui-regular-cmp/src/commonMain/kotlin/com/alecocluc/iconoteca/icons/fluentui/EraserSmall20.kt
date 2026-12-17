package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EraserSmall20: ImageVector
    get() {
        if (_EraserSmall20 != null) {
            return _EraserSmall20!!
        }
        _EraserSmall20 = ImageVector.Builder(
            name = "EraserSmall20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.44f, 11.2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.12f)
                lineToRelative(4.24f, 4.24f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 0f)
                lineToRelative(2.22f, -2.2f)
                arcToRelative(4.06f, 4.06f, 0f, false, true, 0.18f, -1.6f)
                lineToRelative(-0.7f, 0.7f)
                lineToRelative(-4.96f, -4.95f)
                lineToRelative(6.37f, -6.36f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(4.25f, 4.24f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0f, 0.7f)
                lineToRelative(-3.1f, 3.1f)
                arcToRelative(4f, 4f, 0f, false, true, 1.6f, -0.17f)
                lineToRelative(2.2f, -2.22f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.12f)
                lineToRelative(-4.24f, -4.24f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 0f)
                lineTo(2.44f, 11.2f)
                close()
                moveToRelative(0.7f, 1.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(1.7f, -1.7f)
                lineToRelative(4.95f, 4.96f)
                lineToRelative(-1.7f, 1.69f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineTo(3.15f, 12.6f)
                close()
                moveTo(15f, 18f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                close()
            }
        }.build()
        return _EraserSmall20!!
    }

@Suppress("ObjectPropertyName")
private var _EraserSmall20: ImageVector? = null
