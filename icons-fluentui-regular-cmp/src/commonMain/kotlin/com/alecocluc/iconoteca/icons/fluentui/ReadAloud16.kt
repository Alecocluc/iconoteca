package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ReadAloud16: ImageVector
    get() {
        if (_ReadAloud16 != null) {
            return _ReadAloud16!!
        }
        _ReadAloud16 = ImageVector.Builder(
            name = "ReadAloud16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.03f, 1.32f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.65f, -0.29f)
                lineToRelative(0.02f, 0.01f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0.19f, 0.08f)
                lineToRelative(0.5f, 0.27f)
                curveToRelative(0.4f, 0.25f, 0.94f, 0.63f, 1.47f, 1.2f)
                arcTo(8.3f, 8.3f, 0f, false, true, 15f, 8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                curveToRelative(0f, -2.61f, -0.95f, -4.24f, -1.86f, -5.22f)
                arcToRelative(6.07f, 6.07f, 0f, false, false, -1.81f, -1.31f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.3f, -0.65f)
                close()
                moveToRelative(-3.07f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.92f, 0f)
                lineToRelative(-4f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.92f, 0.37f)
                lineTo(4.04f, 11f)
                horizontalLineToRelative(4.92f)
                lineToRelative(1.08f, 2.69f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.92f, -0.38f)
                lineToRelative(-4f, -10f)
                close()
                moveTo(8.56f, 10f)
                horizontalLineTo(4.44f)
                lineTo(6.5f, 4.85f)
                lineTo(8.56f, 10f)
                close()
                moveToRelative(1.66f, -6.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.45f, 0.9f)
                horizontalLineToRelative(0.01f)
                arcToRelative(1.54f, 1.54f, 0f, false, true, 0.24f, 0.15f)
                arcToRelative(3.45f, 3.45f, 0f, false, true, 1.48f, 2.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                arcToRelative(4.45f, 4.45f, 0f, false, false, -2.24f, -3.93f)
                lineToRelative(-0.02f, -0.01f)
                horizontalLineToRelative(-0.01f)
                reflectiveCurveToRelative(0.15f, 0.08f, 0f, 0f)
                close()
                moveToRelative(-0.45f, 0.9f)
                close()
            }
        }.build()
        return _ReadAloud16!!
    }

@Suppress("ObjectPropertyName")
private var _ReadAloud16: ImageVector? = null
