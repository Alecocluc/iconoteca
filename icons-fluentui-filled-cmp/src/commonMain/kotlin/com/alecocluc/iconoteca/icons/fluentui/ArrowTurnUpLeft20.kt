package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowTurnUpLeft20: ImageVector
    get() {
        if (_ArrowTurnUpLeft20 != null) {
            return _ArrowTurnUpLeft20!!
        }
        _ArrowTurnUpLeft20 = ImageVector.Builder(
            name = "ArrowTurnUpLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.28f, 3.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-4f, 4f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(4f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(6.56f, 8.5f)
                horizontalLineTo(13f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(10f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6.56f)
                lineToRelative(2.72f, -2.72f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                close()
            }
        }.build()
        return _ArrowTurnUpLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnUpLeft20: ImageVector? = null
