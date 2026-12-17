package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowForward32: ImageVector
    get() {
        if (_ArrowForward32 != null) {
            return _ArrowForward32!!
        }
        _ArrowForward32 = ImageVector.Builder(
            name = "ArrowForward32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.87f, 6.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 1.76f)
                lineTo(24.73f, 13f)
                horizontalLineToRelative(-9.48f)
                arcTo(12.25f, 12.25f, 0f, false, false, 3f, 25.25f)
                verticalLineToRelative(0.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-0.5f)
                arcToRelative(9.75f, 9.75f, 0f, false, true, 9.75f, -9.75f)
                horizontalLineToRelative(9.48f)
                lineToRelative(-4.86f, 4.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineToRelative(7f, -7f)
                curveToRelative(0.5f, -0.48f, 0.5f, -1.28f, 0f, -1.76f)
                lineToRelative(-7f, -7f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 0f)
                close()
            }
        }.build()
        return _ArrowForward32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowForward32: ImageVector? = null
