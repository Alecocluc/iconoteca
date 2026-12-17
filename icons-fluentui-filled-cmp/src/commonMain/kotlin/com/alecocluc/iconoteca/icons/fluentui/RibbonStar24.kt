package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RibbonStar24: ImageVector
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
                moveTo(17f, 21.25f)
                verticalLineToRelative(-6f)
                arcToRelative(7.97f, 7.97f, 0f, false, true, -10f, 0f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.6f, 0.69f, 0.96f, 1.18f, 0.6f)
                lineTo(12f, 19.18f)
                lineToRelative(3.82f, 2.69f)
                curveToRelative(0.5f, 0.35f, 1.18f, 0f, 1.18f, -0.61f)
                close()
                moveTo(19f, 9f)
                arcTo(7f, 7f, 0f, true, false, 5f, 9f)
                arcToRelative(7f, 7f, 0f, false, false, 14f, 0f)
                close()
                moveToRelative(-6.77f, -3.36f)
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
            }
        }.build()
        return _RibbonStar24!!
    }

@Suppress("ObjectPropertyName")
private var _RibbonStar24: ImageVector? = null
