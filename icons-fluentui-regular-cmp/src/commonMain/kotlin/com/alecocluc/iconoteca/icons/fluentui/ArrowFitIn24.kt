package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowFitIn24: ImageVector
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
                moveTo(6.24f, 7.45f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.04f, 1.06f)
                lineTo(8.52f, 11f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(5.77f)
                lineTo(6.2f, 14.99f)
                arcTo(0.75f, 0.75f, 0f, true, false, 7.3f, 16f)
                lineToRelative(3.5f, -3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.02f)
                lineTo(7.3f, 7.49f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -0.04f)
                close()
                moveToRelative(11.52f, 0f)
                curveToRelative(0.3f, 0.28f, 0.32f, 0.76f, 0.04f, 1.06f)
                lineTo(15.48f, 11f)
                horizontalLineToRelative(5.77f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.77f)
                lineToRelative(2.32f, 2.49f)
                arcTo(0.75f, 0.75f, 0f, true, true, 16.7f, 16f)
                lineToRelative(-3.5f, -3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.02f)
                lineToRelative(3.5f, -3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -0.04f)
                close()
            }
        }.build()
        return _ArrowFitIn24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFitIn24: ImageVector? = null
