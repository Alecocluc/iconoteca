package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CaretDown12: ImageVector
    get() {
        if (_CaretDown12 != null) {
            return _CaretDown12!!
        }
        _CaretDown12 = ImageVector.Builder(
            name = "CaretDown12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.08f, 4.62f)
                arcTo(1f, 1f, 0f, false, true, 4f, 4f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.7f, 1.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, -0.22f, -1.08f)
                close()
                moveTo(4f, 5f)
                lineToRelative(1.82f, 1.82f)
                curveToRelative(0.1f, 0.1f, 0.26f, 0.1f, 0.36f, 0f)
                lineTo(8f, 5f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _CaretDown12!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDown12: ImageVector? = null
