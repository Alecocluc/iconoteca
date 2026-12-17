package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Home48: ImageVector
    get() {
        if (_Home48 != null) {
            return _Home48!!
        }
        _Home48 = ImageVector.Builder(
            name = "Home48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.6f, 5.86f)
                arcToRelative(3.78f, 3.78f, 0f, false, true, 4.8f, 0f)
                lineTo(39.56f, 16.6f)
                curveToRelative(0.9f, 0.73f, 1.43f, 1.85f, 1.43f, 3.03f)
                verticalLineTo(39.1f)
                arcTo(3.86f, 3.86f, 0f, false, true, 37.17f, 43f)
                horizontalLineToRelative(-5.35f)
                arcTo(3.86f, 3.86f, 0f, false, true, 28f, 39.11f)
                verticalLineTo(29.9f)
                curveToRelative(0f, -0.72f, -0.57f, -1.3f, -1.27f, -1.3f)
                horizontalLineToRelative(-5.46f)
                curveToRelative(-0.7f, 0f, -1.27f, 0.58f, -1.27f, 1.3f)
                verticalLineToRelative(9.22f)
                arcTo(3.86f, 3.86f, 0f, false, true, 16.18f, 43f)
                horizontalLineToRelative(-5.36f)
                arcTo(3.86f, 3.86f, 0f, false, true, 7f, 39.11f)
                verticalLineTo(19.63f)
                curveToRelative(0f, -1.18f, 0.53f, -2.3f, 1.43f, -3.03f)
                lineTo(21.61f, 5.86f)
                close()
                moveToRelative(3.2f, 2.02f)
                arcToRelative(1.26f, 1.26f, 0f, false, false, -1.6f, 0f)
                lineTo(10.03f, 18.62f)
                curveToRelative(-0.3f, 0.24f, -0.48f, 0.62f, -0.48f, 1f)
                verticalLineToRelative(19.5f)
                curveToRelative(0f, 0.7f, 0.57f, 1.29f, 1.27f, 1.29f)
                horizontalLineToRelative(5.36f)
                curveToRelative(0.7f, 0f, 1.27f, -0.58f, 1.27f, -1.3f)
                verticalLineTo(29.9f)
                arcTo(3.86f, 3.86f, 0f, false, true, 21.27f, 26f)
                horizontalLineToRelative(5.46f)
                arcToRelative(3.86f, 3.86f, 0f, false, true, 3.82f, 3.89f)
                verticalLineToRelative(9.22f)
                curveToRelative(0f, 0.72f, 0.57f, 1.3f, 1.27f, 1.3f)
                horizontalLineToRelative(5.35f)
                curveToRelative(0.7f, 0f, 1.28f, -0.58f, 1.28f, -1.3f)
                verticalLineTo(19.63f)
                curveToRelative(0f, -0.4f, -0.18f, -0.77f, -0.48f, -1.01f)
                lineTo(24.8f, 7.88f)
                close()
            }
        }.build()
        return _Home48!!
    }

@Suppress("ObjectPropertyName")
private var _Home48: ImageVector? = null
