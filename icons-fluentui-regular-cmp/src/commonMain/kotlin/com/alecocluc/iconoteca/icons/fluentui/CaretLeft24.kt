package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CaretLeft24: ImageVector
    get() {
        if (_CaretLeft24 != null) {
            return _CaretLeft24!!
        }
        _CaretLeft24 = ImageVector.Builder(
            name = "CaretLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.93f, 18.84f)
                curveToRelative(0.8f, 0.7f, 2.07f, 0.13f, 2.07f, -0.94f)
                verticalLineTo(6.1f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.07f, -0.94f)
                lineToRelative(-6.31f, 5.52f)
                curveToRelative(-0.8f, 0.7f, -0.8f, 1.94f, 0f, 2.64f)
                lineToRelative(6.3f, 5.52f)
                close()
                moveToRelative(0.57f, -1.5f)
                lineTo(7.6f, 12.2f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, 0f, -0.38f)
                lineToRelative(5.9f, -5.16f)
                verticalLineToRelative(10.7f)
                close()
            }
        }.build()
        return _CaretLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _CaretLeft24: ImageVector? = null
