package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomeEmpty16: ImageVector
    get() {
        if (_HomeEmpty16 != null) {
            return _HomeEmpty16!!
        }
        _HomeEmpty16 = ImageVector.Builder(
            name = "HomeEmpty16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.31f, 1.26f)
                arcToRelative(1f, 1f, 0f, false, true, 1.38f, 0f)
                lineToRelative(4.84f, 4.58f)
                curveToRelative(0.3f, 0.28f, 0.47f, 0.68f, 0.47f, 1.1f)
                verticalLineToRelative(5.56f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-9f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 12.5f)
                verticalLineTo(6.93f)
                curveToRelative(0f, -0.41f, 0.17f, -0.8f, 0.47f, -1.09f)
                lineTo(7.3f, 1.26f)
                close()
                moveToRelative(-4.15f, 5.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.16f, 0.37f)
                verticalLineToRelative(5.57f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(6.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.16f, -0.36f)
                lineTo(8f, 1.99f)
                lineTo(3.16f, 6.57f)
                close()
            }
        }.build()
        return _HomeEmpty16!!
    }

@Suppress("ObjectPropertyName")
private var _HomeEmpty16: ImageVector? = null
