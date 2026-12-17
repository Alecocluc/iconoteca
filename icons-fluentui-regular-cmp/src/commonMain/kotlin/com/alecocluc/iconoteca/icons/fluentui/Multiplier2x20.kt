package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Multiplier2x20: ImageVector
    get() {
        if (_Multiplier2x20 != null) {
            return _Multiplier2x20!!
        }
        _Multiplier2x20 = ImageVector.Builder(
            name = "Multiplier2x20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6f, 8.09f)
                lineToRelative(0.01f, -0.03f)
                lineToRelative(0.04f, -0.12f)
                curveToRelative(0.04f, -0.11f, 0.1f, -0.25f, 0.2f, -0.39f)
                curveToRelative(0.2f, -0.26f, 0.56f, -0.55f, 1.26f, -0.55f)
                curveToRelative(0.64f, 0f, 1.04f, 0.2f, 1.26f, 0.5f)
                curveToRelative(0.24f, 0.3f, 0.36f, 0.76f, 0.25f, 1.42f)
                curveToRelative(-0.07f, 0.38f, -0.26f, 0.61f, -0.57f, 0.8f)
                curveToRelative(-0.24f, 0.16f, -0.52f, 0.28f, -0.85f, 0.41f)
                lineToRelative(-0.43f, 0.18f)
                curveToRelative(-0.5f, 0.21f, -1.05f, 0.5f, -1.47f, 1f)
                arcToRelative(3.27f, 3.27f, 0f, false, false, -0.69f, 2.19f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, 0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6.04f)
                curveToRelative(0.07f, -0.49f, 0.23f, -0.81f, 0.43f, -1.05f)
                curveToRelative(0.26f, -0.32f, 0.64f, -0.52f, 1.1f, -0.72f)
                curveToRelative(0.1f, -0.05f, 0.2f, -0.1f, 0.32f, -0.14f)
                curveToRelative(0.36f, -0.14f, 0.77f, -0.3f, 1.1f, -0.52f)
                curveToRelative(0.48f, -0.31f, 0.89f, -0.76f, 1.01f, -1.49f)
                curveToRelative(0.14f, -0.84f, 0.02f, -1.62f, -0.44f, -2.2f)
                curveTo(9.1f, 6.29f, 8.37f, 6f, 7.5f, 6f)
                arcToRelative(2.44f, 2.44f, 0f, false, false, -2.48f, 1.88f)
                verticalLineToRelative(0.03f)
                horizontalLineToRelative(-0.01f)
                curveToRelative(0f, 0.03f, -0.04f, 0.27f, 0f, 0f)
                arcTo(0.5f, 0.5f, 0f, false, false, 6f, 8.1f)
                close()
                moveToRelative(5.86f, 2.06f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(12.3f, 12f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(13f, 12.71f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(13.71f, 12f)
                lineToRelative(1.14f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(13f, 11.29f)
                lineToRelative(-1.14f, -1.14f)
                close()
            }
        }.build()
        return _Multiplier2x20!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier2x20: ImageVector? = null
