package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.NavigateNext: ImageVector
    get() {
        if (_NavigateNext != null) {
            return _NavigateNext!!
        }
        _NavigateNext = ImageVector.Builder(
            name = "NavigateNext",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.31f, 6.71f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineTo(13.19f, 12f)
                lineToRelative(-3.88f, 3.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                lineToRelative(4.59f, -4.59f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineTo(10.72f, 6.7f)
                curveToRelative(-0.38f, -0.38f, -1.02f, -0.38f, -1.41f, 0.01f)
                close()
            }
        }.build()
        return _NavigateNext!!
    }

@Suppress("ObjectPropertyName")
private var _NavigateNext: ImageVector? = null
