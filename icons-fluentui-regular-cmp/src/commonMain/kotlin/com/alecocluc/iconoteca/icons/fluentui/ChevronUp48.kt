package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronUp48: ImageVector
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
                moveTo(39.63f, 31.88f)
                curveToRelative(-0.48f, 0.5f, -1.28f, 0.5f, -1.76f, 0f)
                lineTo(24f, 18.02f)
                lineTo(10.13f, 31.88f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(14.75f, -14.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineToRelative(14.75f, 14.75f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                close()
            }
        }.build()
        return _ChevronUp48!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronUp48: ImageVector? = null
