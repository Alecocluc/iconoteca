package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cube16: ImageVector
    get() {
        if (_Cube16 != null) {
            return _Cube16!!
        }
        _Cube16 = ImageVector.Builder(
            name = "Cube16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.7f, 5.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.92f)
                lineToRelative(3.2f, 1.37f)
                verticalLineToRelative(3.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(7.33f)
                lineToRelative(3.2f, -1.37f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.4f, -0.92f)
                lineTo(8f, 6.46f)
                lineTo(4.7f, 5.04f)
                close()
                moveToRelative(4.38f, -3.66f)
                arcToRelative(3f, 3f, 0f, false, false, -2.16f, 0f)
                lineToRelative(-4.96f, 1.9f)
                arcTo(1.5f, 1.5f, 0f, false, false, 1f, 4.69f)
                verticalLineToRelative(6.63f)
                curveToRelative(0f, 0.62f, 0.38f, 1.18f, 0.96f, 1.4f)
                lineToRelative(4.96f, 1.91f)
                arcToRelative(3f, 3f, 0f, false, false, 2.16f, 0f)
                lineToRelative(4.96f, -1.9f)
                curveToRelative(0.58f, -0.23f, 0.96f, -0.79f, 0.96f, -1.4f)
                verticalLineTo(4.68f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.96f, -1.4f)
                lineTo(9.08f, 1.38f)
                close()
                moveToRelative(-1.8f, 0.93f)
                arcToRelative(2f, 2f, 0f, false, true, 1.44f, 0f)
                lineToRelative(4.96f, 1.9f)
                curveToRelative(0.2f, 0.08f, 0.32f, 0.27f, 0.32f, 0.48f)
                verticalLineToRelative(6.62f)
                curveToRelative(0f, 0.2f, -0.13f, 0.4f, -0.32f, 0.47f)
                lineToRelative(-4.96f, 1.9f)
                arcToRelative(2f, 2f, 0f, false, true, -1.44f, 0f)
                lineToRelative(-4.96f, -1.9f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2f, 11.3f)
                verticalLineTo(4.7f)
                curveToRelative(0f, -0.21f, 0.13f, -0.4f, 0.32f, -0.47f)
                lineToRelative(4.96f, -1.9f)
                close()
            }
        }.build()
        return _Cube16!!
    }

@Suppress("ObjectPropertyName")
private var _Cube16: ImageVector? = null
