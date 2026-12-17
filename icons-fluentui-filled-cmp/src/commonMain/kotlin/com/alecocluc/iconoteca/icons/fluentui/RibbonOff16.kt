package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RibbonOff16: ImageVector
    get() {
        if (_RibbonOff16 != null) {
            return _RibbonOff16!!
        }
        _RibbonOff16 = ImageVector.Builder(
            name = "RibbonOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.38f, 4.09f)
                arcTo(4.98f, 4.98f, 0f, false, false, 8f, 11f)
                curveToRelative(0.68f, 0f, 1.32f, -0.13f, 1.91f, -0.38f)
                lineToRelative(0.76f, 0.76f)
                arcTo(5.98f, 5.98f, 0f, false, true, 5f, 11.2f)
                verticalLineToRelative(3.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.76f, 0.43f)
                lineTo(8f, 13.58f)
                lineToRelative(2.24f, 1.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.76f, -0.43f)
                verticalLineToRelative(-2.8f)
                lineToRelative(3.15f, 3.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(3.38f, 4.1f)
                close()
                moveTo(13f, 6f)
                curveToRelative(0f, 1.35f, -0.53f, 2.57f, -1.4f, 3.47f)
                lineTo(4.53f, 2.4f)
                arcTo(4.98f, 4.98f, 0f, false, true, 13f, 6f)
                close()
            }
        }.build()
        return _RibbonOff16!!
    }

@Suppress("ObjectPropertyName")
private var _RibbonOff16: ImageVector? = null
