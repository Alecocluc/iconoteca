package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BoxEdit24: ImageVector
    get() {
        if (_BoxEdit24 != null) {
            return _BoxEdit24!!
        }
        _BoxEdit24 = ImageVector.Builder(
            name = "BoxEdit24",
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
                verticalLineToRelative(6.84f)
                lineToRelative(5.64f, -5.65f)
                arcToRelative(3.29f, 3.29f, 0f, false, true, 3.61f, -0.7f)
                verticalLineTo(7.2f)
                close()
                moveToRelative(-10.75f, 3.58f)
                verticalLineToRelative(9.9f)
                lineToRelative(-0.19f, 0.74f)
                lineToRelative(-0.04f, 0.22f)
                arcToRelative(3.73f, 3.73f, 0f, false, true, -0.43f, -0.14f)
                lineToRelative(-7.5f, -3.04f)
                curveTo(2.43f, 18.18f, 2f, 17.54f, 2f, 16.83f)
                verticalLineTo(7.19f)
                lineToRelative(9.25f, 3.58f)
                close()
                moveTo(2.63f, 5.83f)
                lineTo(12f, 9.45f)
                lineToRelative(3.92f, -1.52f)
                lineToRelative(-9.55f, -3.7f)
                lineTo(3.1f, 5.54f)
                curveToRelative(-0.17f, 0.07f, -0.32f, 0.16f, -0.46f, 0.28f)
                close()
                moveToRelative(16.47f, 6.84f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.78f, -0.7f, 1.25f)
                lineToRelative(-0.47f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.53f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _BoxEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _BoxEdit24: ImageVector? = null
