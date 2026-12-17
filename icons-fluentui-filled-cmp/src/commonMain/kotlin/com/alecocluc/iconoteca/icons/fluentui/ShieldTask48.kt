package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShieldTask48: ImageVector
    get() {
        if (_ShieldTask48 != null) {
            return _ShieldTask48!!
        }
        _ShieldTask48 = ImageVector.Builder(
            name = "ShieldTask48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.13f, 4.35f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.73f, 0f)
                curveToRelative(2.76f, 2.64f, 6.69f, 4.08f, 10.04f, 4.84f)
                arcToRelative(35.65f, 35.65f, 0f, false, false, 5.86f, 0.81f)
                horizontalLineToRelative(0.02f)
                curveToRelative(0.68f, 0.02f, 1.22f, 0.57f, 1.22f, 1.25f)
                verticalLineTo(21f)
                curveToRelative(0f, 9.5f, -5.06f, 19.02f, -17.63f, 22.94f)
                curveToRelative(-0.24f, 0.08f, -0.5f, 0.08f, -0.74f, 0f)
                curveToRelative(-6.24f, -1.95f, -10.67f, -5.29f, -13.53f, -9.42f)
                arcTo(23.95f, 23.95f, 0f, false, true, 6f, 20.75f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.68f, 0.54f, -1.23f, 1.22f, -1.25f)
                horizontalLineToRelative(0.02f)
                arcToRelative(9.4f, 9.4f, 0f, false, false, 0.41f, -0.02f)
                lineToRelative(1.25f, -0.1f)
                curveToRelative(1.06f, -0.11f, 2.54f, -0.32f, 4.2f, -0.7f)
                curveToRelative(3.35f, -0.75f, 7.28f, -2.19f, 10.03f, -4.83f)
                close()
                moveToRelative(9.48f, 14.8f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.72f, -1.8f)
                lineTo(20.77f, 27f)
                lineToRelative(-3.64f, -3.63f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineToRelative(4.5f, 4.5f)
                curveToRelative(0.48f, 0.48f, 1.25f, 0.5f, 1.74f, 0.02f)
                lineToRelative(11f, -10.5f)
                close()
            }
        }.build()
        return _ShieldTask48!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldTask48: ImageVector? = null
