package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BoxCheckmark24: ImageVector
    get() {
        if (_BoxCheckmark24 != null) {
            return _BoxCheckmark24!!
        }
        _BoxCheckmark24 = ImageVector.Builder(
            name = "BoxCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.6f, 2.51f)
                curveToRelative(0.9f, -0.36f, 1.9f, -0.36f, 2.8f, 0f)
                lineToRelative(7.5f, 3.04f)
                curveToRelative(0.67f, 0.27f, 1.1f, 0.91f, 1.1f, 1.62f)
                verticalLineToRelative(5.64f)
                arcToRelative(6.52f, 6.52f, 0f, false, false, -1.5f, -1.08f)
                verticalLineTo(7.77f)
                lineToRelative(-7.75f, 3f)
                verticalLineToRelative(2.3f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -1.5f, 2.64f)
                verticalLineToRelative(-4.95f)
                lineTo(3.5f, 7.75f)
                verticalLineToRelative(9.08f)
                curveToRelative(0f, 0.1f, 0.06f, 0.2f, 0.16f, 0.23f)
                lineToRelative(7.5f, 3.04f)
                lineToRelative(0.09f, 0.04f)
                lineToRelative(0.19f, 0.07f)
                lineToRelative(0.18f, 0.06f)
                curveToRelative(0.25f, 0.53f, 0.56f, 1.01f, 0.94f, 1.45f)
                curveToRelative(-0.66f, 0.1f, -1.34f, 0.02f, -1.97f, -0.23f)
                lineToRelative(-7.5f, -3.04f)
                curveTo(2.43f, 18.18f, 2f, 17.54f, 2f, 16.83f)
                verticalLineTo(7.17f)
                curveToRelative(0f, -0.7f, 0.43f, -1.35f, 1.1f, -1.62f)
                lineToRelative(7.5f, -3.04f)
                close()
                moveToRelative(2.25f, 1.4f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -1.7f, 0f)
                lineToRelative(-1.9f, 0.77f)
                lineToRelative(7.52f, 2.93f)
                lineToRelative(2.67f, -1.03f)
                lineToRelative(-6.6f, -2.68f)
                close()
                moveTo(4.59f, 6.55f)
                lineTo(12f, 9.45f)
                lineToRelative(2.7f, -1.04f)
                lineTo(7.21f, 5.5f)
                lineTo(4.59f, 6.56f)
                close()
                moveTo(17.5f, 23f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, 11f)
                close()
                moveToRelative(-1f, -4.2f)
                lineToRelative(3.65f, -3.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-4f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(1.65f, 1.64f)
                close()
            }
        }.build()
        return _BoxCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _BoxCheckmark24: ImageVector? = null
