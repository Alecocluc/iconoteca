package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RibbonOff24: ImageVector
    get() {
        if (_RibbonOff24 != null) {
            return _RibbonOff24!!
        }
        _RibbonOff24 = ImageVector.Builder(
            name = "RibbonOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.45f, 6.51f)
                arcTo(6.98f, 6.98f, 0f, false, false, 12f, 16f)
                curveToRelative(0.88f, 0f, 1.71f, -0.16f, 2.49f, -0.45f)
                lineToRelative(0.76f, 0.76f)
                arcTo(7.97f, 7.97f, 0f, false, true, 7f, 15.25f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.6f, 0.69f, 0.96f, 1.18f, 0.6f)
                lineTo(12f, 19.18f)
                lineToRelative(3.82f, 2.69f)
                curveToRelative(0.5f, 0.35f, 1.18f, 0f, 1.18f, -0.61f)
                verticalLineToRelative(-3.19f)
                lineToRelative(3.72f, 3.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(3.23f, 3.23f)
                close()
                moveToRelative(1.7f, -2.55f)
                lineToRelative(9.89f, 9.9f)
                arcToRelative(7f, 7f, 0f, false, false, -9.9f, -9.9f)
                close()
            }
        }.build()
        return _RibbonOff24!!
    }

@Suppress("ObjectPropertyName")
private var _RibbonOff24: ImageVector? = null
