package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUndo48: ImageVector
    get() {
        if (_ArrowUndo48 != null) {
            return _ArrowUndo48!!
        }
        _ArrowUndo48 = ImageVector.Builder(
            name = "ArrowUndo48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 5.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                verticalLineToRelative(11.48f)
                lineToRelative(7.9f, -8.06f)
                curveToRelative(5.57f, -6.3f, 14.95f, -6.16f, 19.93f, -0.67f)
                curveToRelative(5f, 5.52f, 3.38f, 13.31f, 0.03f, 17.23f)
                horizontalLineToRelative(-0.01f)
                lineToRelative(-2.26f, 2.55f)
                lineToRelative(-2.54f, 2.54f)
                lineToRelative(-4.24f, 4.16f)
                lineToRelative(-8.25f, 8.33f)
                lineToRelative(-0.5f, 0.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2.12f, -2.12f)
                lineToRelative(0.5f, -0.5f)
                lineToRelative(8.25f, -8.34f)
                lineToRelative(4.25f, -4.17f)
                lineToRelative(2.47f, -2.46f)
                lineToRelative(2.18f, -2.46f)
                curveToRelative(2.63f, -3.09f, 3.74f, -9.14f, 0.02f, -13.24f)
                curveToRelative(-3.74f, -4.12f, -11.05f, -4.37f, -15.49f, 0.67f)
                lineToRelative(-0.02f, 0.03f)
                lineTo(12.22f, 19f)
                horizontalLineTo(23.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                horizontalLineToRelative(-15f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7f, 20.5f)
                verticalLineToRelative(-15f)
                close()
            }
        }.build()
        return _ArrowUndo48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUndo48: ImageVector? = null
