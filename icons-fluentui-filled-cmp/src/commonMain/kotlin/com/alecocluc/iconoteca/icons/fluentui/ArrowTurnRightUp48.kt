package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowTurnRightUp48: ImageVector
    get() {
        if (_ArrowTurnRightUp48 != null) {
            return _ArrowTurnRightUp48!!
        }
        _ArrowTurnRightUp48 = ImageVector.Builder(
            name = "ArrowTurnRightUp48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 35f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(18f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 7.5f, -7.5f)
                verticalLineTo(13.12f)
                lineToRelative(6.44f, 6.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, -2.12f)
                lineToRelative(-9f, -9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 0f)
                lineToRelative(-9f, 9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 2.12f)
                lineTo(30f, 13.12f)
                verticalLineTo(30.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-18f)
                close()
            }
        }.build()
        return _ArrowTurnRightUp48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnRightUp48: ImageVector? = null
