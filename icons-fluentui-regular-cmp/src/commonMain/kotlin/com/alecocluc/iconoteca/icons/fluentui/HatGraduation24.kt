package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HatGraduation24: ImageVector
    get() {
        if (_HatGraduation24 != null) {
            return _HatGraduation24!!
        }
        _HatGraduation24 = ImageVector.Builder(
            name = "HatGraduation24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.9f, 3.7f)
                arcToRelative(3.87f, 3.87f, 0f, false, true, 4.2f, 0f)
                lineToRelative(8.05f, 5.17f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.01f, 1.26f)
                lineTo(19f, 12.19f)
                verticalLineToRelative(5.56f)
                curveToRelative(0f, 0.16f, -0.05f, 0.32f, -0.15f, 0.45f)
                lineToRelative(-0.01f, 0.02f)
                arcToRelative(2.23f, 2.23f, 0f, false, true, -0.11f, 0.13f)
                arcToRelative(7.43f, 7.43f, 0f, false, true, -1.57f, 1.29f)
                arcTo(9.7f, 9.7f, 0f, false, true, 12f, 21f)
                arcToRelative(9.7f, 9.7f, 0f, false, true, -5.16f, -1.36f)
                arcToRelative(7.43f, 7.43f, 0f, false, true, -1.69f, -1.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.15f, -0.45f)
                verticalLineTo(12.2f)
                lineToRelative(-2f, -1.3f)
                verticalLineToRelative(5.36f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                verticalLineTo(9.5f)
                curveToRelative(0f, -0.27f, 0.14f, -0.5f, 0.36f, -0.64f)
                lineTo(9.9f, 3.7f)
                close()
                moveToRelative(4.22f, 11.68f)
                arcToRelative(3.88f, 3.88f, 0f, false, true, -4.24f, 0f)
                lineToRelative(-3.38f, -2.2f)
                verticalLineToRelative(4.29f)
                lineToRelative(0.13f, 0.13f)
                curveToRelative(0.21f, 0.2f, 0.54f, 0.48f, 1f, 0.76f)
                arcTo(8.2f, 8.2f, 0f, false, false, 12f, 19.5f)
                arcToRelative(8.2f, 8.2f, 0f, false, false, 4.37f, -1.14f)
                arcToRelative(5.93f, 5.93f, 0f, false, false, 1.13f, -0.89f)
                verticalLineToRelative(-4.3f)
                lineToRelative(-3.38f, 2.21f)
                close()
                moveToRelative(-0.84f, -10.42f)
                curveToRelative(-0.78f, -0.5f, -1.78f, -0.5f, -2.56f, 0f)
                lineTo(3.63f, 9.51f)
                lineToRelative(7.07f, 4.62f)
                curveToRelative(0.79f, 0.51f, 1.81f, 0.51f, 2.6f, 0f)
                lineToRelative(7.07f, -4.62f)
                lineToRelative(-7.09f, -4.55f)
                close()
            }
        }.build()
        return _HatGraduation24!!
    }

@Suppress("ObjectPropertyName")
private var _HatGraduation24: ImageVector? = null
