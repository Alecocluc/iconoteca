package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowMaximizeVertical20: ImageVector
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
                moveTo(9.65f, 1.4f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(2.12f, 2.13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(10.5f, 2.96f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(2.96f)
                lineTo(8.23f, 4.23f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineTo(9.65f, 1.4f)
                close()
                moveTo(4f, 10f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-11f)
                arcTo(0.5f, 0.5f, 0f, false, true, 4f, 10f)
                close()
                moveToRelative(6.5f, 7.04f)
                verticalLineTo(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4.54f)
                lineToRelative(-1.27f, -1.27f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2.12f, 2.13f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(2.12f, -2.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.71f)
                lineToRelative(-1.27f, 1.27f)
                close()
            }
        }.build()
        return _ArrowMaximizeVertical20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMaximizeVertical20: ImageVector? = null
