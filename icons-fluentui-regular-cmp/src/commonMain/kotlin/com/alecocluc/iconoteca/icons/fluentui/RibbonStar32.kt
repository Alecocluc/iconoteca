package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RibbonStar32: ImageVector
    get() {
        if (_RibbonStar32 != null) {
            return _RibbonStar32!!
        }
        _RibbonStar32 = ImageVector.Builder(
            name = "RibbonStar32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(17.68f, 9.93f)
                lineToRelative(-1.34f, -2.72f)
                arcToRelative(0.37f, 0.37f, 0f, false, false, -0.68f, 0f)
                lineToRelative(-1.34f, 2.72f)
                lineToRelative(-3f, 0.43f)
                arcToRelative(0.37f, 0.37f, 0f, false, false, -0.2f, 0.64f)
                lineToRelative(2.17f, 2.12f)
                lineToRelative(-0.52f, 2.99f)
                curveToRelative(-0.05f, 0.3f, 0.27f, 0.54f, 0.55f, 0.4f)
                lineTo(16f, 15.08f)
                lineToRelative(2.68f, 1.41f)
                curveToRelative(0.28f, 0.15f, 0.6f, -0.09f, 0.55f, -0.4f)
                lineToRelative(-0.52f, -2.98f)
                lineTo(20.9f, 11f)
                curveToRelative(0.22f, -0.21f, 0.1f, -0.6f, -0.21f, -0.64f)
                lineToRelative(-3f, -0.43f)
                close()
                moveTo(6f, 12f)
                arcToRelative(10f, 10f, 0f, true, true, 16f, 8f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1.51f, 0.86f)
                lineTo(16f, 27.16f)
                lineToRelative(-4.49f, 2.7f)
                arcTo(1f, 1f, 0f, false, true, 10f, 29f)
                verticalLineToRelative(-9f)
                arcToRelative(9.98f, 9.98f, 0f, false, true, -4f, -8f)
                close()
                moveToRelative(10f, -8f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(4f, 23.23f)
                verticalLineToRelative(-6.06f)
                arcToRelative(9.97f, 9.97f, 0f, false, true, -8f, 0f)
                verticalLineToRelative(6.06f)
                lineToRelative(3.49f, -2.09f)
                arcToRelative(1f, 1f, 0f, false, true, 1.02f, 0f)
                lineToRelative(3.49f, 2.1f)
                close()
            }
        }.build()
        return _RibbonStar32!!
    }

@Suppress("ObjectPropertyName")
private var _RibbonStar32: ImageVector? = null
