package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowMaximizeVertical20: ImageVector
    get() {
        if (_ArrowMaximizeVertical20 != null) {
            return _ArrowMaximizeVertical20!!
        }
        _ArrowMaximizeVertical20 = ImageVector.Builder(
            name = "ArrowMaximizeVertical20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.58f, 1.33f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0.84f, 0f)
                lineToRelative(2.13f, 2.13f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.85f, 0.84f)
                lineToRelative(-1.1f, -1.1f)
                verticalLineToRelative(4.3f)
                arcToRelative(0.6f, 0.6f, 0f, true, true, -1.2f, 0f)
                verticalLineTo(3.2f)
                lineTo(8.3f, 4.3f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.85f, -0.84f)
                lineToRelative(2.13f, -2.13f)
                close()
                moveTo(3.9f, 10f)
                curveToRelative(0f, -0.33f, 0.27f, -0.6f, 0.6f, -0.6f)
                horizontalLineToRelative(11f)
                arcToRelative(0.6f, 0.6f, 0f, true, true, 0f, 1.2f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.6f, -0.6f)
                close()
                moveToRelative(6.7f, 6.8f)
                verticalLineToRelative(-4.3f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -1.2f, 0f)
                verticalLineToRelative(4.3f)
                lineToRelative(-1.1f, -1.1f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.85f, 0.85f)
                lineToRelative(2.13f, 2.12f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0.84f, 0f)
                lineToRelative(2.13f, -2.12f)
                arcToRelative(0.6f, 0.6f, 0f, true, false, -0.85f, -0.85f)
                lineToRelative(-1.1f, 1.1f)
                close()
            }
        }.build()
        return _ArrowMaximizeVertical20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMaximizeVertical20: ImageVector? = null
