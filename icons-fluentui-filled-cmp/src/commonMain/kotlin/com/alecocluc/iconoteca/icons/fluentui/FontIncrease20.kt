package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FontIncrease20: ImageVector
    get() {
        if (_FontIncrease20 != null) {
            return _FontIncrease20!!
        }
        _FontIncrease20 = ImageVector.Builder(
            name = "FontIncrease20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.24f, 4.82f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, -1.14f)
                lineToRelative(1.75f, -1.5f)
                curveToRelative(0.28f, -0.24f, 0.7f, -0.24f, 0.98f, 0f)
                lineToRelative(1.75f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -0.98f, 1.14f)
                lineTo(15.5f, 3.74f)
                lineToRelative(-1.26f, 1.08f)
                close()
                moveTo(10f, 3.75f)
                curveToRelative(-0.3f, 0f, -0.58f, 0.18f, -0.7f, 0.47f)
                lineToRelative(-4.5f, 11f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.4f, 0.56f)
                lineToRelative(1.44f, -3.53f)
                horizontalLineToRelative(4.72f)
                lineToRelative(1.45f, 3.53f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.38f, -0.56f)
                lineToRelative(-4.5f, -11f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.69f, -0.47f)
                close()
                moveToRelative(0f, 2.73f)
                lineToRelative(1.75f, 4.27f)
                horizontalLineToRelative(-3.5f)
                lineTo(10f, 6.48f)
                close()
            }
        }.build()
        return _FontIncrease20!!
    }

@Suppress("ObjectPropertyName")
private var _FontIncrease20: ImageVector? = null
