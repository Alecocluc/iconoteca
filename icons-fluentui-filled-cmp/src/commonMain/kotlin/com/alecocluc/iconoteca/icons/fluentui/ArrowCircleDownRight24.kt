package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCircleDownRight24: ImageVector
    get() {
        if (_ArrowCircleDownRight24 != null) {
            return _ArrowCircleDownRight24!!
        }
        _ArrowCircleDownRight24 = ImageVector.Builder(
            name = "ArrowCircleDownRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 22f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, -20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, 20f)
                close()
                moveToRelative(2.5f, -13.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(4.74f)
                lineTo(8.22f, 9.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(5.22f, 5.17f)
                verticalLineTo(8.75f)
                close()
            }
        }.build()
        return _ArrowCircleDownRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleDownRight24: ImageVector? = null
