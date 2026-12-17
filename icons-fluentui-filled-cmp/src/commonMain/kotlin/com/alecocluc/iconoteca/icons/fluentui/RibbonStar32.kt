package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RibbonStar32: ImageVector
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
                moveTo(10f, 29f)
                verticalLineToRelative(-7.19f)
                arcToRelative(11.45f, 11.45f, 0f, false, false, 12f, 0f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, false, true, -1.51f, 0.86f)
                lineTo(16f, 27.16f)
                lineToRelative(-4.49f, 2.7f)
                arcTo(1f, 1f, 0f, false, true, 10f, 29f)
                close()
                moveToRelative(6f, -7f)
                arcToRelative(9.98f, 9.98f, 0f, true, false, 0f, -20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, 20f)
                close()
                moveToRelative(1.68f, -12.07f)
                lineToRelative(3f, 0.43f)
                curveToRelative(0.3f, 0.05f, 0.43f, 0.43f, 0.2f, 0.64f)
                lineToRelative(-2.16f, 2.12f)
                lineToRelative(0.5f, 2.99f)
                curveToRelative(0.06f, 0.3f, -0.26f, 0.54f, -0.54f, 0.4f)
                lineTo(16f, 15.08f)
                lineToRelative(-2.68f, 1.41f)
                arcToRelative(0.37f, 0.37f, 0f, false, true, -0.55f, -0.4f)
                lineToRelative(0.52f, -2.98f)
                lineTo(11.1f, 11f)
                arcToRelative(0.37f, 0.37f, 0f, false, true, 0.21f, -0.64f)
                lineToRelative(3f, -0.43f)
                lineToRelative(1.34f, -2.72f)
                arcToRelative(0.37f, 0.37f, 0f, false, true, 0.68f, 0f)
                lineToRelative(1.34f, 2.72f)
                close()
            }
        }.build()
        return _RibbonStar32!!
    }

@Suppress("ObjectPropertyName")
private var _RibbonStar32: ImageVector? = null
