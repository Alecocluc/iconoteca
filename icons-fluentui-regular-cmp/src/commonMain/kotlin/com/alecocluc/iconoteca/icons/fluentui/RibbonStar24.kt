package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RibbonStar24: ImageVector
    get() {
        if (_RibbonStar24 != null) {
            return _RibbonStar24!!
        }
        _RibbonStar24 = ImageVector.Builder(
            name = "RibbonStar24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.23f, 5.64f)
                lineToRelative(0.91f, 1.86f)
                lineToRelative(2.05f, 0.29f)
                curveToRelative(0.2f, 0.03f, 0.29f, 0.29f, 0.14f, 0.44f)
                lineToRelative(-1.48f, 1.44f)
                lineToRelative(0.35f, 2.03f)
                curveToRelative(0.03f, 0.21f, -0.19f, 0.37f, -0.37f, 0.27f)
                lineTo(12f, 11.01f)
                lineToRelative(-1.83f, 0.96f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.37f, -0.27f)
                lineToRelative(0.35f, -2.03f)
                lineToRelative(-1.48f, -1.44f)
                arcToRelative(0.26f, 0.26f, 0f, false, true, 0.14f, -0.44f)
                lineToRelative(2.05f, -0.3f)
                lineToRelative(0.91f, -1.85f)
                curveToRelative(0.1f, -0.19f, 0.37f, -0.19f, 0.46f, 0f)
                close()
                moveTo(19f, 9f)
                arcToRelative(7f, 7f, 0f, true, false, -12f, 4.9f)
                verticalLineTo(21.35f)
                curveToRelative(0.08f, 0.55f, 0.71f, 0.84f, 1.18f, 0.51f)
                lineTo(12f, 19.18f)
                lineToRelative(3.82f, 2.68f)
                lineToRelative(0.09f, 0.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.09f, -0.67f)
                verticalLineTo(13.9f)
                curveToRelative(1.24f, -1.26f, 2f, -3f, 2f, -4.9f)
                close()
                moveToRelative(-3.5f, 6.06f)
                verticalLineToRelative(4.75f)
                lineToRelative(-3.07f, -2.16f)
                lineToRelative(-0.1f, -0.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.76f, 0.06f)
                lineTo(8.5f, 19.8f)
                verticalLineToRelative(-4.74f)
                arcToRelative(6.97f, 6.97f, 0f, false, false, 7f, 0f)
                close()
                moveTo(6.5f, 9f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -11f, 0f)
                close()
            }
        }.build()
        return _RibbonStar24!!
    }

@Suppress("ObjectPropertyName")
private var _RibbonStar24: ImageVector? = null
