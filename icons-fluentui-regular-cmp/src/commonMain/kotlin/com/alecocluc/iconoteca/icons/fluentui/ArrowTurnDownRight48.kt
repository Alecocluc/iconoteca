package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTurnDownRight48: ImageVector
    get() {
        if (_ArrowTurnDownRight48 != null) {
            return _ArrowTurnDownRight48!!
        }
        _ArrowTurnDownRight48 = ImageVector.Builder(
            name = "ArrowTurnDownRight48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 7.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(18.5f)
                curveToRelative(0f, 4f, 3.25f, 7.25f, 7.25f, 7.25f)
                horizontalLineToRelative(18.17f)
                lineToRelative(-7.04f, 6.85f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.74f, 1.8f)
                lineToRelative(9.5f, -9.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -1.8f)
                lineToRelative(-9.5f, -9.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.74f, 1.8f)
                lineToRelative(7.55f, 7.35f)
                horizontalLineTo(17.25f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -4.75f, -4.75f)
                verticalLineTo(7.25f)
                close()
            }
        }.build()
        return _ArrowTurnDownRight48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnDownRight48: ImageVector? = null
