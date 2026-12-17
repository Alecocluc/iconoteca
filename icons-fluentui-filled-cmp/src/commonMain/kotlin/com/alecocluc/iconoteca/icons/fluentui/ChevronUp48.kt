package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronUp48: ImageVector
    get() {
        if (_ChevronUp48 != null) {
            return _ChevronUp48!!
        }
        _ChevronUp48 = ImageVector.Builder(
            name = "ChevronUp48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(39.56f, 32.06f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 0f)
                lineTo(24f, 18.62f)
                lineTo(10.56f, 32.06f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, -2.12f)
                lineToRelative(14.5f, -14.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                lineToRelative(14.5f, 14.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                close()
            }
        }.build()
        return _ChevronUp48!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronUp48: ImageVector? = null
