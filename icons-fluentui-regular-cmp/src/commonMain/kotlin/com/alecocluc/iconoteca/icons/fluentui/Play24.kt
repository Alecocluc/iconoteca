package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Play24: ImageVector
    get() {
        if (_Play24 != null) {
            return _Play24!!
        }
        _Play24 = ImageVector.Builder(
            name = "Play24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.6f, 4.61f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.1f, 0.66f)
                verticalLineToRelative(13.46f)
                curveToRelative(0f, 0.56f, 0.6f, 0.93f, 1.1f, 0.65f)
                lineToRelative(12.37f, -6.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.32f)
                lineTo(7.61f, 4.61f)
                close()
                moveTo(5f, 5.27f)
                curveToRelative(0f, -1.7f, 1.83f, -2.79f, 3.33f, -1.97f)
                lineToRelative(12.36f, 6.72f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, 3.96f)
                lineTo(8.33f, 20.7f)
                arcTo(2.25f, 2.25f, 0f, false, true, 5f, 18.73f)
                verticalLineTo(5.27f)
                close()
            }
        }.build()
        return _Play24!!
    }

@Suppress("ObjectPropertyName")
private var _Play24: ImageVector? = null
