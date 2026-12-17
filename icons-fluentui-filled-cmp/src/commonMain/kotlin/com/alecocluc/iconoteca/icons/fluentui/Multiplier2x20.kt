package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Multiplier2x20: ImageVector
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
                moveTo(5.7f, 8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.8f, -0.7f)
                lineToRelative(0.02f, -0.1f)
                curveToRelative(0.02f, -0.08f, 0.06f, -0.19f, 0.13f, -0.3f)
                curveToRelative(0.1f, -0.16f, 0.34f, -0.4f, 0.95f, -0.4f)
                curveToRelative(0.58f, 0f, 0.86f, 0.19f, 1f, 0.38f)
                curveToRelative(0.16f, 0.22f, 0.27f, 0.61f, 0.16f, 1.24f)
                arcToRelative(0.78f, 0.78f, 0f, false, true, -0.4f, 0.6f)
                curveToRelative(-0.2f, 0.13f, -0.42f, 0.2f, -0.72f, 0.31f)
                lineToRelative(-0.43f, 0.17f)
                curveToRelative(-0.47f, 0.18f, -1.06f, 0.45f, -1.5f, 1f)
                curveToRelative(-0.46f, 0.55f, -0.7f, 1.3f, -0.7f, 2.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.74f, 0.75f)
                horizontalLineTo(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.58f)
                curveToRelative(0.07f, -0.28f, 0.17f, -0.47f, 0.28f, -0.6f)
                curveToRelative(0.2f, -0.24f, 0.48f, -0.4f, 0.9f, -0.56f)
                lineToRelative(0.27f, -0.1f)
                curveToRelative(0.34f, -0.12f, 0.77f, -0.28f, 1.12f, -0.5f)
                curveToRelative(0.52f, -0.32f, 0.95f, -0.82f, 1.09f, -1.61f)
                arcToRelative(3.1f, 3.1f, 0f, false, false, -0.42f, -2.38f)
                curveToRelative(-0.5f, -0.69f, -1.3f, -1f, -2.22f, -1f)
                curveToRelative(-1.13f, 0f, -1.83f, 0.5f, -2.2f, 1.1f)
                arcTo(2.53f, 2.53f, 0f, false, false, 5f, 7.92f)
                verticalLineToRelative(0.02f)
                curveToRelative(-0.02f, 0.41f, 0.29f, 0.77f, 0.7f, 0.8f)
                close()
                moveToRelative(6.58f, 1.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(0.72f, 0.72f)
                lineToRelative(-0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(0.72f, -0.72f)
                lineToRelative(0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-0.72f, -0.72f)
                lineToRelative(0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-0.72f, 0.72f)
                lineToRelative(-0.72f, -0.72f)
                close()
            }
        }.build()
        return _Multiplier2x20!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier2x20: ImageVector? = null
