package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Box24: ImageVector
    get() {
        if (_Box24 != null) {
            return _Box24!!
        }
        _Box24 = ImageVector.Builder(
            name = "Box24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.4f, 2.51f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -2.8f, 0f)
                lineToRelative(-2.2f, 0.9f)
                lineTo(18f, 7.12f)
                lineToRelative(3.37f, -1.3f)
                curveToRelative(-0.14f, -0.12f, -0.3f, -0.2f, -0.46f, -0.28f)
                lineToRelative(-7.5f, -3.04f)
                close()
                moveTo(22f, 7.2f)
                lineToRelative(-9.25f, 3.58f)
                verticalLineToRelative(10.92f)
                curveToRelative(0.22f, -0.05f, 0.44f, -0.11f, 0.66f, -0.2f)
                lineToRelative(7.5f, -3.04f)
                curveToRelative(0.66f, -0.27f, 1.09f, -0.91f, 1.09f, -1.62f)
                verticalLineTo(7.19f)
                close()
                moveTo(11.25f, 21.7f)
                verticalLineTo(10.77f)
                lineTo(2f, 7.19f)
                verticalLineToRelative(9.64f)
                curveToRelative(0f, 0.71f, 0.43f, 1.35f, 1.1f, 1.62f)
                lineToRelative(7.5f, 3.04f)
                curveToRelative(0.2f, 0.09f, 0.43f, 0.15f, 0.65f, 0.2f)
                close()
                moveTo(2.63f, 5.83f)
                lineTo(12f, 9.45f)
                lineToRelative(3.92f, -1.52f)
                lineToRelative(-9.55f, -3.7f)
                lineTo(3.1f, 5.54f)
                curveToRelative(-0.17f, 0.07f, -0.32f, 0.16f, -0.46f, 0.28f)
                close()
            }
        }.build()
        return _Box24!!
    }

@Suppress("ObjectPropertyName")
private var _Box24: ImageVector? = null
