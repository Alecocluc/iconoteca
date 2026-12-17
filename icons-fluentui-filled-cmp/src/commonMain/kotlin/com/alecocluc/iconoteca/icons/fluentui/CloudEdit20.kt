package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudEdit20: ImageVector
    get() {
        if (_CloudEdit20 != null) {
            return _CloudEdit20!!
        }
        _CloudEdit20 = ImageVector.Builder(
            name = "CloudEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.65f, 8.25f)
                curveTo(14.4f, 5.92f, 12.82f, 4f, 10f, 4f)
                curveTo(7.18f, 4f, 5.59f, 5.9f, 5.35f, 8.25f)
                horizontalLineToRelative(-0.07f)
                arcTo(3.33f, 3.33f, 0f, false, false, 2f, 11.62f)
                arcTo(3.33f, 3.33f, 0f, false, false, 5.28f, 15f)
                horizontalLineToRelative(3.2f)
                curveToRelative(0.15f, -0.5f, 0.42f, -0.96f, 0.8f, -1.33f)
                lineToRelative(4.82f, -4.83f)
                curveToRelative(0.25f, -0.25f, 0.54f, -0.45f, 0.85f, -0.59f)
                horizontalLineTo(14.65f)
                close()
                moveToRelative(0.16f, 1.3f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -0.58f, 1.02f)
                lineToRelative(-0.37f, 1.5f)
                arcToRelative(0.89f, 0.89f, 0f, false, false, 1.08f, 1.07f)
                lineToRelative(1.5f, -0.37f)
                curveToRelative(0.38f, -0.1f, 0.73f, -0.3f, 1.01f, -0.58f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, false, false, -2.64f, -2.64f)
                close()
            }
        }.build()
        return _CloudEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _CloudEdit20: ImageVector? = null
