package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDownRight24: ImageVector
    get() {
        if (_ArrowDownRight24 != null) {
            return _ArrowDownRight24!!
        }
        _ArrowDownRight24 = ImageVector.Builder(
            name = "ArrowDownRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.75f, 21f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                horizontalLineToRelative(7.67f)
                lineTo(3.22f, 4.3f)
                arcTo(0.76f, 0.76f, 0f, true, true, 4.3f, 3.23f)
                lineToRelative(15.2f, 15.2f)
                verticalLineToRelative(-7.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.42f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-9.5f)
                close()
            }
        }.build()
        return _ArrowDownRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownRight24: ImageVector? = null
