package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCircleUpLeft24: ImageVector
    get() {
        if (_ArrowCircleUpLeft24 != null) {
            return _ArrowCircleUpLeft24!!
        }
        _ArrowCircleUpLeft24 = ImageVector.Builder(
            name = "ArrowCircleUpLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 9.5f)
                horizontalLineToRelative(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-4.64f)
                lineToRelative(5.22f, 5.17f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(10.5f, 9.5f)
                close()
                moveTo(22f, 12f)
                arcToRelative(10f, 10f, 0f, true, true, -20f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, 20f, 0f)
                close()
                moveToRelative(-10f, 8.5f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, 0f, -17f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, 17f)
                close()
            }
        }.build()
        return _ArrowCircleUpLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleUpLeft24: ImageVector? = null
