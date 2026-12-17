package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomeCheckmark16: ImageVector
    get() {
        if (_HomeCheckmark16 != null) {
            return _HomeCheckmark16!!
        }
        _HomeCheckmark16 = ImageVector.Builder(
            name = "HomeCheckmark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.31f, 1.27f)
                arcToRelative(1f, 1f, 0f, false, true, 1.38f, 0f)
                lineToRelative(4.84f, 4.58f)
                curveToRelative(0.3f, 0.28f, 0.47f, 0.68f, 0.47f, 1.09f)
                verticalLineToRelative(5.56f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-9f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 12.5f)
                verticalLineTo(6.94f)
                curveToRelative(0f, -0.41f, 0.17f, -0.8f, 0.47f, -1.1f)
                lineTo(7.3f, 1.28f)
                close()
                moveToRelative(5.53f, 5.3f)
                lineTo(8f, 2f)
                lineTo(3.16f, 6.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.16f, 0.37f)
                verticalLineToRelative(5.56f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(6.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.16f, -0.37f)
                close()
                moveToRelative(-1.99f, 0.08f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.52f, 0f, 0.71f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(7f, 9.8f)
                lineToRelative(3.15f, -3.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _HomeCheckmark16!!
    }

@Suppress("ObjectPropertyName")
private var _HomeCheckmark16: ImageVector? = null
