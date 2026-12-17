package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FontDecrease20: ImageVector
    get() {
        if (_FontDecrease20 != null) {
            return _FontDecrease20!!
        }
        _FontDecrease20 = ImageVector.Builder(
            name = "FontDecrease20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.24f, 2.18f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, 1.14f)
                lineToRelative(1.75f, 1.5f)
                curveToRelative(0.28f, 0.24f, 0.7f, 0.24f, 0.98f, 0f)
                lineToRelative(1.75f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.98f, -1.14f)
                lineTo(15.5f, 3.26f)
                lineToRelative(-1.26f, -1.08f)
                close()
                moveTo(10f, 4f)
                curveToRelative(-0.3f, 0f, -0.58f, 0.19f, -0.7f, 0.47f)
                lineToRelative(-4.25f, 10.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.4f, 0.56f)
                lineTo(7.87f, 12f)
                horizontalLineToRelative(4.26f)
                lineToRelative(1.42f, 3.53f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.4f, -0.56f)
                lineTo(10.7f, 4.47f)
                arcTo(0.75f, 0.75f, 0f, false, false, 10f, 4f)
                close()
                moveToRelative(0f, 2.75f)
                lineToRelative(1.52f, 3.75f)
                horizontalLineTo(8.48f)
                lineTo(10f, 6.75f)
                close()
            }
        }.build()
        return _FontDecrease20!!
    }

@Suppress("ObjectPropertyName")
private var _FontDecrease20: ImageVector? = null
