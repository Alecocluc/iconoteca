package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Scan20: ImageVector
    get() {
        if (_Scan20 != null) {
            return _Scan20!!
        }
        _Scan20 = ImageVector.Builder(
            name = "Scan20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.91f, 5.19f)
                arcToRelative(6.98f, 6.98f, 0f, false, true, 5.65f, -2.17f)
                lineTo(7.4f, 8.5f)
                curveToRelative(-0.1f, 0.18f, -0.19f, 0.36f, -0.25f, 0.56f)
                lineTo(4.91f, 5.2f)
                close()
                moveToRelative(-0.67f, 0.83f)
                lineToRelative(3.12f, 5.4f)
                arcToRelative(3f, 3f, 0f, false, false, 0.4f, 0.58f)
                horizontalLineTo(3.3f)
                arcToRelative(7f, 7f, 0f, false, true, 0.95f, -5.98f)
                close()
                moveTo(8.27f, 11f)
                lineToRelative(-0.04f, -0.06f)
                arcTo(2f, 2f, 0f, false, true, 11.73f, 9f)
                lineToRelative(0.04f, 0.06f)
                arcTo(2f, 2f, 0f, false, true, 8.27f, 11f)
                close()
                moveToRelative(1.12f, -3.94f)
                lineToRelative(2.23f, -3.87f)
                curveToRelative(2.08f, 0.5f, 3.8f, 1.92f, 4.7f, 3.81f)
                horizontalLineTo(10f)
                curveToRelative(-0.21f, 0f, -0.42f, 0.02f, -0.61f, 0.06f)
                close()
                moveToRelative(2.85f, 0.94f)
                horizontalLineToRelative(4.47f)
                arcToRelative(7f, 7f, 0f, false, true, -0.95f, 5.98f)
                lineToRelative(-3.12f, -5.4f)
                curveToRelative(-0.1f, -0.2f, -0.25f, -0.4f, -0.4f, -0.58f)
                close()
                moveToRelative(0.61f, 2.94f)
                lineToRelative(2.24f, 3.87f)
                arcToRelative(6.98f, 6.98f, 0f, false, true, -5.65f, 2.17f)
                lineToRelative(3.16f, -5.48f)
                curveToRelative(0.1f, -0.18f, 0.19f, -0.36f, 0.25f, -0.56f)
                close()
                moveToRelative(-2.24f, 2f)
                lineTo(8.38f, 16.8f)
                arcTo(7.01f, 7.01f, 0f, false, true, 3.68f, 13f)
                horizontalLineTo(10f)
                curveToRelative(0.21f, 0f, 0.42f, -0.02f, 0.61f, -0.06f)
                close()
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _Scan20!!
    }

@Suppress("ObjectPropertyName")
private var _Scan20: ImageVector? = null
