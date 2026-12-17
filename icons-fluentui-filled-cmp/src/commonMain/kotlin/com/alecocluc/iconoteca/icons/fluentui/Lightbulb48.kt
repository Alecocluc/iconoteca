package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Lightbulb48: ImageVector
    get() {
        if (_Lightbulb48 != null) {
            return _Lightbulb48!!
        }
        _Lightbulb48 = ImageVector.Builder(
            name = "Lightbulb48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                arcToRelative(14.5f, 14.5f, 0f, false, false, -9.79f, 25.2f)
                curveToRelative(0.45f, 0.4f, 0.75f, 0.87f, 0.87f, 1.34f)
                lineToRelative(1.27f, 4.96f)
                horizontalLineToRelative(15.3f)
                lineToRelative(1.27f, -4.96f)
                curveToRelative(0.12f, -0.47f, 0.42f, -0.93f, 0.87f, -1.34f)
                arcTo(14.5f, 14.5f, 0f, false, false, 24f, 4f)
                close()
                moveToRelative(7f, 34f)
                horizontalLineTo(17f)
                lineToRelative(0.61f, 2.43f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.6f, 3.57f)
                horizontalLineToRelative(3.57f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.6f, -3.57f)
                lineToRelative(0.63f, -2.43f)
                close()
            }
        }.build()
        return _Lightbulb48!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb48: ImageVector? = null
