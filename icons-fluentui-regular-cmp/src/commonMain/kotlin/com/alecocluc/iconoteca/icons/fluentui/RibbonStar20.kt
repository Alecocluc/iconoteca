package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RibbonStar20: ImageVector
    get() {
        if (_RibbonStar20 != null) {
            return _RibbonStar20!!
        }
        _RibbonStar20 = ImageVector.Builder(
            name = "RibbonStar20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.16f, 5.1f)
                arcToRelative(0.18f, 0.18f, 0f, false, false, -0.31f, 0f)
                lineToRelative(-0.72f, 1.55f)
                arcToRelative(0.18f, 0.18f, 0f, false, true, -0.14f, 0.1f)
                lineToRelative(-1.7f, 0.2f)
                curveToRelative(-0.15f, 0.02f, -0.2f, 0.2f, -0.1f, 0.3f)
                lineToRelative(1.26f, 1.17f)
                curveToRelative(0.05f, 0.04f, 0.07f, 0.1f, 0.05f, 0.16f)
                lineToRelative(-0.33f, 1.68f)
                curveToRelative(-0.03f, 0.15f, 0.13f, 0.26f, 0.26f, 0.19f)
                lineToRelative(1.49f, -0.84f)
                arcToRelative(0.17f, 0.17f, 0f, false, true, 0.17f, 0f)
                lineToRelative(1.5f, 0.84f)
                curveToRelative(0.12f, 0.07f, 0.28f, -0.04f, 0.25f, -0.19f)
                lineToRelative(-0.33f, -1.68f)
                arcToRelative(0.18f, 0.18f, 0f, false, true, 0.05f, -0.16f)
                lineToRelative(1.26f, -1.16f)
                arcToRelative(0.17f, 0.17f, 0f, false, false, -0.1f, -0.3f)
                lineToRelative(-1.7f, -0.2f)
                arcToRelative(0.18f, 0.18f, 0f, false, true, -0.14f, -0.1f)
                lineToRelative(-0.72f, -1.56f)
                close()
                moveTo(16f, 8f)
                curveToRelative(0f, 1.78f, -0.77f, 3.37f, -2f, 4.47f)
                verticalLineToRelative(5.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.75f, 0.43f)
                lineTo(10f, 16.08f)
                lineToRelative(-3.25f, 1.85f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6f, 17.5f)
                verticalLineToRelative(-5.03f)
                arcTo(5.98f, 5.98f, 0f, false, true, 10f, 2f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                close()
                moveToRelative(-6f, 6f)
                curveToRelative(-1.1f, 0f, -2.12f, -0.3f, -3f, -0.8f)
                verticalLineToRelative(3.44f)
                lineToRelative(2.75f, -1.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0f)
                lineTo(13f, 16.64f)
                verticalLineTo(13.2f)
                curveToRelative(-0.88f, 0.5f, -1.9f, 0.8f, -3f, 0.8f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, -10f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, 10f)
                close()
            }
        }.build()
        return _RibbonStar20!!
    }

@Suppress("ObjectPropertyName")
private var _RibbonStar20: ImageVector? = null
