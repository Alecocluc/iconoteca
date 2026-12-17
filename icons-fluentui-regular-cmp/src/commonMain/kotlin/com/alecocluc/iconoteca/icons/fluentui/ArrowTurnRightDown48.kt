package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTurnRightDown48: ImageVector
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
                moveTo(7.25f, 12.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(18.5f)
                curveToRelative(4f, 0f, 7.25f, 3.25f, 7.25f, 7.25f)
                verticalLineToRelative(18.17f)
                lineToRelative(6.85f, -7.04f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.8f, 1.74f)
                lineToRelative(-9.25f, 9.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.8f, 0f)
                lineToRelative(-9.25f, -9.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.8f, -1.74f)
                lineToRelative(7.35f, 7.55f)
                verticalLineTo(17.25f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, -4.75f, -4.75f)
                horizontalLineTo(7.25f)
                close()
            }
        }.build()
        return _ArrowTurnRightDown48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnRightDown48: ImageVector? = null
