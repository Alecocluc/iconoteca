package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RibbonStar20: ImageVector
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
                moveTo(16f, 8f)
                arcTo(6f, 6f, 0f, true, true, 4f, 8f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveTo(9.85f, 5.1f)
                lineToRelative(-0.72f, 1.55f)
                arcToRelative(0.18f, 0.18f, 0f, false, true, -0.14f, 0.1f)
                lineToRelative(-1.7f, 0.2f)
                curveToRelative(-0.14f, 0.02f, -0.2f, 0.2f, -0.1f, 0.3f)
                lineToRelative(1.26f, 1.17f)
                curveToRelative(0.05f, 0.04f, 0.07f, 0.1f, 0.05f, 0.16f)
                lineToRelative(-0.33f, 1.68f)
                curveToRelative(-0.03f, 0.15f, 0.13f, 0.26f, 0.26f, 0.19f)
                lineToRelative(1.49f, -0.84f)
                arcToRelative(0.18f, 0.18f, 0f, false, true, 0.17f, 0f)
                lineToRelative(1.5f, 0.84f)
                curveToRelative(0.12f, 0.07f, 0.28f, -0.04f, 0.25f, -0.19f)
                lineToRelative(-0.33f, -1.68f)
                arcToRelative(0.17f, 0.17f, 0f, false, true, 0.05f, -0.16f)
                lineToRelative(1.26f, -1.16f)
                arcToRelative(0.18f, 0.18f, 0f, false, false, -0.1f, -0.3f)
                lineToRelative(-1.7f, -0.2f)
                arcToRelative(0.17f, 0.17f, 0f, false, true, -0.14f, -0.1f)
                lineToRelative(-0.72f, -1.56f)
                arcToRelative(0.17f, 0.17f, 0f, false, false, -0.31f, 0f)
                close()
                moveTo(10f, 15f)
                curveToRelative(1.49f, 0f, 2.87f, -0.46f, 4f, -1.25f)
                verticalLineToRelative(3.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, 0.4f)
                lineTo(10f, 16f)
                lineToRelative(-3.2f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, -0.4f)
                verticalLineToRelative(-3.75f)
                arcTo(6.97f, 6.97f, 0f, false, false, 10f, 15f)
                close()
            }
        }.build()
        return _RibbonStar20!!
    }

@Suppress("ObjectPropertyName")
private var _RibbonStar20: ImageVector? = null
