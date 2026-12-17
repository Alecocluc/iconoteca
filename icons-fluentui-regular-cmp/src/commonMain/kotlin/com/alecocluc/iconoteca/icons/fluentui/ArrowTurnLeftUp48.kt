package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTurnLeftUp48: ImageVector
    get() {
        if (_ArrowTurnLeftUp48 != null) {
            return _ArrowTurnLeftUp48!!
        }
        _ArrowTurnLeftUp48 = ImageVector.Builder(
            name = "ArrowTurnLeftUp48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40.75f, 35.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-18.5f)
                curveToRelative(-4f, 0f, -7.25f, -3.25f, -7.25f, -7.25f)
                verticalLineTo(12.58f)
                lineToRelative(-6.85f, 7.04f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.8f, -1.74f)
                lineToRelative(9.25f, -9.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.8f, 0f)
                lineToRelative(9.25f, 9.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.8f, 1.74f)
                lineToRelative(-7.35f, -7.55f)
                verticalLineToRelative(18.68f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.75f, 4.75f)
                horizontalLineToRelative(18.5f)
                close()
            }
        }.build()
        return _ArrowTurnLeftUp48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnLeftUp48: ImageVector? = null
