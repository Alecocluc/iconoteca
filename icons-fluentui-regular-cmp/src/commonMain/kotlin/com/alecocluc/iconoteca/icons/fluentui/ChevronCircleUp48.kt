package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronCircleUp48: ImageVector
    get() {
        if (_ChevronCircleUp48 != null) {
            return _ChevronCircleUp48!!
        }
        _ChevronCircleUp48 = ImageVector.Builder(
            name = "ChevronCircleUp48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 24f)
                arcToRelative(17.5f, 17.5f, 0f, true, false, 35f, 0f)
                arcToRelative(17.5f, 17.5f, 0f, false, false, -35f, 0f)
                close()
                moveTo(24f, 44f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, -40f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, 40f)
                close()
                moveToRelative(-8.62f, -16.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(9.5f, -9.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineToRelative(9.5f, 9.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineTo(24f, 19.02f)
                lineToRelative(-8.62f, 8.61f)
                close()
            }
        }.build()
        return _ChevronCircleUp48!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronCircleUp48: ImageVector? = null
