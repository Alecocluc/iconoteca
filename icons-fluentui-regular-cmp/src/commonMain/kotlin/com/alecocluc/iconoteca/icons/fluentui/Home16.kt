package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Home16: ImageVector
    get() {
        if (_Home16 != null) {
            return _Home16!!
        }
        _Home16 = ImageVector.Builder(
            name = "Home16",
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
                horizontalLineToRelative(-2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 12.5f)
                verticalLineTo(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 12.5f)
                verticalLineTo(6.93f)
                curveToRelative(0f, -0.41f, 0.17f, -0.8f, 0.47f, -1.09f)
                lineTo(7.3f, 1.26f)
                close()
                moveTo(8f, 2f)
                lineTo(3.16f, 6.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.16f, 0.36f)
                verticalLineToRelative(5.57f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(10f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(6.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.16f, -0.36f)
                lineTo(8f, 1.99f)
                close()
            }
        }.build()
        return _Home16!!
    }

@Suppress("ObjectPropertyName")
private var _Home16: ImageVector? = null
