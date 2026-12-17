package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowFitIn24: ImageVector
    get() {
        if (_ArrowFitIn24 != null) {
            return _ArrowFitIn24!!
        }
        _ArrowFitIn24 = ImageVector.Builder(
            name = "ArrowFitIn24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.82f, 7.52f)
                arcToRelative(1f, 1f, 0f, false, false, -0.05f, 1.41f)
                lineTo(7.7f, 11f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(4.7f)
                lineToRelative(-1.93f, 2.07f)
                arcToRelative(1f, 1f, 0f, false, false, 1.46f, 1.36f)
                lineToRelative(3.5f, -3.75f)
                arcToRelative(1.04f, 1.04f, 0f, false, false, 0.15f, -0.2f)
                arcToRelative(1f, 1f, 0f, false, false, -0.15f, -1.16f)
                lineToRelative(-3.5f, -3.75f)
                arcToRelative(1f, 1f, 0f, false, false, -1.41f, -0.05f)
                close()
                moveToRelative(12.36f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 0.05f, 1.41f)
                lineTo(16.3f, 11f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-4.7f)
                lineToRelative(1.93f, 2.07f)
                arcToRelative(1f, 1f, 0f, false, true, -1.46f, 1.36f)
                lineToRelative(-3.5f, -3.75f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, -0.15f, -0.2f)
                arcToRelative(1f, 1f, 0f, false, true, 0.15f, -1.16f)
                lineToRelative(3.5f, -3.75f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, -0.05f)
                close()
            }
        }.build()
        return _ArrowFitIn24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFitIn24: ImageVector? = null
