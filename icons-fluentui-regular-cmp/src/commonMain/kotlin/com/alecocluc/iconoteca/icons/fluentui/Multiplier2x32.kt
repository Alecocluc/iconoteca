package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Multiplier2x32: ImageVector
    get() {
        if (_Multiplier2x32 != null) {
            return _Multiplier2x32!!
        }
        _Multiplier2x32 = ImageVector.Builder(
            name = "Multiplier2x32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.39f, 12.7f)
                verticalLineToRelative(-0.04f)
                lineToRelative(0.07f, -0.2f)
                curveToRelative(0.06f, -0.17f, 0.17f, -0.4f, 0.34f, -0.63f)
                curveToRelative(0.31f, -0.42f, 0.89f, -0.9f, 2.07f, -0.9f)
                curveToRelative(1.07f, 0f, 1.72f, 0.35f, 2.09f, 0.81f)
                curveToRelative(0.37f, 0.48f, 0.58f, 1.25f, 0.39f, 2.36f)
                curveToRelative(-0.1f, 0.62f, -0.42f, 0.99f, -0.92f, 1.31f)
                curveToRelative(-0.42f, 0.27f, -0.88f, 0.46f, -1.45f, 0.7f)
                lineToRelative(-0.76f, 0.3f)
                arcToRelative(6.7f, 6.7f, 0f, false, false, -2.6f, 1.78f)
                arcToRelative(5.8f, 5.8f, 0f, false, false, -1.22f, 3.88f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6.93f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineTo(9.48f)
                arcToRelative(3.2f, 3.2f, 0f, false, true, 0.68f, -1.6f)
                arcTo(4.77f, 4.77f, 0f, false, true, 12f, 18.25f)
                lineToRelative(0.56f, -0.23f)
                curveToRelative(0.63f, -0.25f, 1.35f, -0.55f, 1.94f, -0.92f)
                arcToRelative(3.8f, 3.8f, 0f, false, false, 1.8f, -2.66f)
                arcToRelative(4.89f, 4.89f, 0f, false, false, -0.78f, -3.93f)
                arcToRelative(4.48f, 4.48f, 0f, false, false, -3.66f, -1.58f)
                arcToRelative(4.37f, 4.37f, 0f, false, false, -4.44f, 3.37f)
                lineToRelative(-0.01f, 0.04f)
                verticalLineToRelative(0.02f)
                reflectiveCurveToRelative(-0.09f, 0.5f, 0f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 1.96f, 0.35f)
                verticalLineToRelative(-0.01f)
                close()
                moveToRelative(10.32f, 3.6f)
                arcToRelative(1f, 1f, 0f, true, false, -1.42f, 1.4f)
                lineToRelative(1.8f, 1.8f)
                lineToRelative(-1.8f, 1.8f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, 1.4f)
                lineToRelative(1.79f, -1.79f)
                lineToRelative(1.8f, 1.8f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, -1.42f)
                lineToRelative(-1.79f, -1.79f)
                lineToRelative(1.8f, -1.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.4f)
                lineToRelative(-1.79f, 1.79f)
                lineToRelative(-1.8f, -1.8f)
                close()
            }
        }.build()
        return _Multiplier2x32!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier2x32: ImageVector? = null
