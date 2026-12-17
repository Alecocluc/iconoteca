package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CheckmarkUnderlineCircle16: ImageVector
    get() {
        if (_CheckmarkUnderlineCircle16 != null) {
            return _CheckmarkUnderlineCircle16!!
        }
        _CheckmarkUnderlineCircle16 = ImageVector.Builder(
            name = "CheckmarkUnderlineCircle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 13f)
                arcTo(5f, 5f, 0f, true, true, 8f, 3f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, 10f)
                close()
                moveToRelative(0f, 1f)
                arcTo(6f, 6f, 0f, true, false, 8f, 2f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveToRelative(2.86f, -8.85f)
                curveToRelative(0.19f, 0.2f, 0.19f, 0.52f, 0f, 0.72f)
                lineTo(7.97f, 8.85f)
                arcToRelative(0.48f, 0.48f, 0f, false, true, -0.7f, 0f)
                lineTo(6.15f, 7.68f)
                arcToRelative(0.52f, 0.52f, 0f, false, true, 0f, -0.72f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(0.78f, 0.81f)
                lineToRelative(2.54f, -2.62f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveTo(6f, 10.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _CheckmarkUnderlineCircle16!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkUnderlineCircle16: ImageVector? = null
