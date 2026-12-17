package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CaretLeft12: ImageVector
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
                moveTo(8f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -1.7f, -0.72f)
                lineToRelative(-2.04f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.43f)
                lineToRelative(2.04f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 1.7f, -0.7f)
                verticalLineTo(3.99f)
                close()
                moveTo(4.96f, 6f)
                lineTo(7f, 4f)
                verticalLineToRelative(4f)
                lineTo(4.96f, 6f)
                close()
            }
        }.build()
        return _CaretLeft12!!
    }

@Suppress("ObjectPropertyName")
private var _CaretLeft12: ImageVector? = null
