package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDownRight20: ImageVector
    get() {
        if (_ArrowDownRight20 != null) {
            return _ArrowDownRight20!!
        }
        _ArrowDownRight20 = ImageVector.Builder(
            name = "ArrowDownRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 16.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                verticalLineToRelative(5.69f)
                lineTo(4.28f, 3.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(14.44f, 15.5f)
                horizontalLineToRelative(-5.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.74f, 0.75f)
                close()
            }
        }.build()
        return _ArrowDownRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownRight20: ImageVector? = null
