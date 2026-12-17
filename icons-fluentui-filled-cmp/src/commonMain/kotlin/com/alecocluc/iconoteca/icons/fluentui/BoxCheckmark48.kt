package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BoxCheckmark48: ImageVector
    get() {
        if (_BoxCheckmark48 != null) {
            return _BoxCheckmark48!!
        }
        _BoxCheckmark48 = ImageVector.Builder(
            name = "BoxCheckmark48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26.32f, 4.83f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, -4.64f, 0f)
                lineToRelative(-5.3f, 2.12f)
                lineToRelative(18.75f, 7.5f)
                lineToRelative(7.34f, -2.93f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -1.14f, -0.69f)
                lineToRelative(-15f, -6f)
                close()
                moveToRelative(5.44f, 10.97f)
                lineTo(13.02f, 8.3f)
                lineToRelative(-6.35f, 2.53f)
                curveToRelative(-0.42f, 0.17f, -0.8f, 0.4f, -1.14f, 0.69f)
                lineTo(24f, 18.9f)
                lineToRelative(7.76f, -3.1f)
                close()
                moveTo(4f, 14.78f)
                curveToRelative(0f, -0.39f, 0.05f, -0.76f, 0.15f, -1.12f)
                lineToRelative(18.6f, 7.44f)
                verticalLineToRelative(9.54f)
                arcToRelative(12.98f, 12.98f, 0f, false, false, 0f, 8.72f)
                verticalLineToRelative(4.13f)
                arcToRelative(6.24f, 6.24f, 0f, false, true, -1.07f, -0.32f)
                lineToRelative(-15f, -6f)
                arcTo(4.25f, 4.25f, 0f, false, true, 4f, 33.21f)
                verticalLineTo(14.78f)
                close()
                moveTo(35f, 22f)
                curveToRelative(3.5f, 0f, 6.66f, 1.38f, 9f, 3.62f)
                verticalLineTo(14.78f)
                curveToRelative(0f, -0.39f, -0.05f, -0.76f, -0.15f, -1.12f)
                lineToRelative(-18.6f, 7.44f)
                verticalLineToRelative(5.3f)
                curveTo(27.63f, 23.7f, 31.12f, 22f, 35f, 22f)
                close()
                moveToRelative(11f, 13f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-12.3f, 4.7f)
                lineToRelative(8f, -8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineTo(33f, 37.58f)
                lineToRelative(-3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(4f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                close()
            }
        }.build()
        return _BoxCheckmark48!!
    }

@Suppress("ObjectPropertyName")
private var _BoxCheckmark48: ImageVector? = null
