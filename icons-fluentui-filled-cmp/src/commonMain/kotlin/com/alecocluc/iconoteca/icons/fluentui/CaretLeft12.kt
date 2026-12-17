package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CaretLeft12: ImageVector
    get() {
        if (_CaretLeft12 != null) {
            return _CaretLeft12!!
        }
        _CaretLeft12 = ImageVector.Builder(
            name = "CaretLeft12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.3f, 3.28f)
                arcTo(1f, 1f, 0f, false, true, 8f, 4f)
                verticalLineToRelative(4.02f)
                arcToRelative(1f, 1f, 0f, false, true, -1.7f, 0.7f)
                lineToRelative(-2.04f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                lineToRelative(2.04f, -2f)
                close()
            }
        }.build()
        return _CaretLeft12!!
    }

@Suppress("ObjectPropertyName")
private var _CaretLeft12: ImageVector? = null
