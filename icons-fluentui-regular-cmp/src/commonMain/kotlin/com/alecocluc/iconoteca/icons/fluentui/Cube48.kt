package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cube48: ImageVector
    get() {
        if (_Cube48 != null) {
            return _Cube48!!
        }
        _Cube48 = ImageVector.Builder(
            name = "Cube48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.25f, 15.6f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1f, 2.3f)
                lineToRelative(9.5f, 4.17f)
                verticalLineToRelative(9.18f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                verticalLineToRelative(-9.18f)
                lineToRelative(9.5f, -4.18f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1f, -2.28f)
                lineTo(24f, 19.88f)
                lineToRelative(-9.75f, -4.27f)
                close()
                moveTo(26.32f, 5.34f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, -4.64f, 0f)
                lineToRelative(-15f, 6f)
                arcTo(4.25f, 4.25f, 0f, false, false, 4f, 15.29f)
                verticalLineToRelative(17.44f)
                curveToRelative(0f, 1.74f, 1.06f, 3.3f, 2.67f, 3.95f)
                lineToRelative(15f, 6f)
                curveToRelative(1.5f, 0.6f, 3.16f, 0.6f, 4.65f, 0f)
                lineToRelative(15f, -6f)
                arcTo(4.25f, 4.25f, 0f, false, false, 44f, 32.72f)
                verticalLineTo(15.28f)
                curveToRelative(0f, -1.74f, -1.06f, -3.3f, -2.67f, -3.94f)
                lineToRelative(-15f, -6f)
                close()
                moveToRelative(-3.71f, 2.32f)
                curveToRelative(0.9f, -0.35f, 1.89f, -0.35f, 2.78f, 0f)
                lineToRelative(15.01f, 6f)
                curveToRelative(0.66f, 0.27f, 1.1f, 0.92f, 1.1f, 1.63f)
                verticalLineToRelative(17.44f)
                curveToRelative(0f, 0.71f, -0.44f, 1.36f, -1.1f, 1.62f)
                lineToRelative(-15f, 6f)
                curveToRelative(-0.9f, 0.36f, -1.9f, 0.36f, -2.8f, 0f)
                lineToRelative(-15f, -6f)
                curveToRelative(-0.66f, -0.26f, -1.1f, -0.9f, -1.1f, -1.62f)
                verticalLineTo(15.28f)
                curveToRelative(0f, -0.71f, 0.44f, -1.36f, 1.1f, -1.62f)
                lineToRelative(15f, -6f)
                close()
            }
        }.build()
        return _Cube48!!
    }

@Suppress("ObjectPropertyName")
private var _Cube48: ImageVector? = null
