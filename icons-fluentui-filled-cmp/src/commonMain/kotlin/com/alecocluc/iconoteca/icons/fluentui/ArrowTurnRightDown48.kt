package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowTurnRightDown48: ImageVector
    get() {
        if (_ArrowTurnRightDown48 != null) {
            return _ArrowTurnRightDown48!!
        }
        _ArrowTurnRightDown48 = ImageVector.Builder(
            name = "ArrowTurnRightDown48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 13f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(18f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 7.5f, 7.5f)
                verticalLineToRelative(17.38f)
                lineToRelative(6.44f, -6.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 2.12f)
                lineToRelative(-9f, 9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 0f)
                lineToRelative(-9f, -9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, -2.12f)
                lineTo(30f, 34.88f)
                verticalLineTo(17.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, -4.5f)
                horizontalLineToRelative(-18f)
                close()
            }
        }.build()
        return _ArrowTurnRightDown48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnRightDown48: ImageVector? = null
