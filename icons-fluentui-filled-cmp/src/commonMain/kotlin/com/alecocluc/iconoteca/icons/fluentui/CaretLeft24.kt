package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CaretLeft24: ImageVector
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
                moveTo(15f, 17.9f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.07f, 0.94f)
                lineToRelative(-6.31f, -5.52f)
                curveToRelative(-0.8f, -0.7f, -0.8f, -1.94f, 0f, -2.64f)
                lineToRelative(6.3f, -5.52f)
                curveToRelative(0.82f, -0.7f, 2.08f, -0.13f, 2.08f, 0.94f)
                verticalLineToRelative(11.8f)
                close()
            }
        }.build()
        return _CaretLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _CaretLeft24: ImageVector? = null
