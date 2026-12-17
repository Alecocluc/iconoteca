package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Lightbulb48: ImageVector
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
                moveTo(12f, 18.5f)
                arcToRelative(12f, 12f, 0f, true, true, 20.1f, 8.85f)
                arcToRelative(5.31f, 5.31f, 0f, false, false, -1.6f, 2.57f)
                lineToRelative(-1.18f, 4.58f)
                horizontalLineTo(18.68f)
                lineToRelative(-1.18f, -4.58f)
                arcToRelative(5.31f, 5.31f, 0f, false, false, -1.6f, -2.57f)
                curveTo(13.5f, 25.15f, 12f, 22f, 12f, 18.5f)
                close()
                moveTo(19.32f, 37f)
                horizontalLineToRelative(9.36f)
                lineToRelative(-0.72f, 2.8f)
                curveToRelative(-0.25f, 1f, -1.15f, 1.7f, -2.18f, 1.7f)
                horizontalLineToRelative(-3.56f)
                curveToRelative(-1.03f, 0f, -1.93f, -0.7f, -2.18f, -1.7f)
                lineToRelative(-0.72f, -2.8f)
                close()
                moveTo(24f, 4f)
                arcToRelative(14.5f, 14.5f, 0f, false, false, -9.79f, 25.2f)
                curveToRelative(0.45f, 0.4f, 0.75f, 0.87f, 0.87f, 1.34f)
                lineToRelative(2.53f, 9.89f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.6f, 3.57f)
                horizontalLineToRelative(3.57f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.6f, -3.57f)
                lineToRelative(2.54f, -9.89f)
                curveToRelative(0.12f, -0.47f, 0.42f, -0.93f, 0.87f, -1.34f)
                arcTo(14.5f, 14.5f, 0f, false, false, 24f, 4f)
                close()
            }
        }.build()
        return _Lightbulb48!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb48: ImageVector? = null
