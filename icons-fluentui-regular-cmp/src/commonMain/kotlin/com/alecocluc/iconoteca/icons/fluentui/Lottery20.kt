package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Lottery20: ImageVector
    get() {
        if (_Lottery20 != null) {
            return _Lottery20!!
        }
        _Lottery20 = ImageVector.Builder(
            name = "Lottery20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 3.67f)
                arcToRelative(2f, 2f, 0f, false, true, 3f, 0f)
                curveToRelative(0.3f, -0.17f, 0.6f, -0.31f, 0.94f, -0.42f)
                arcToRelative(3f, 3f, 0f, false, false, -4.88f, 0f)
                curveToRelative(0.33f, 0.1f, 0.65f, 0.25f, 0.95f, 0.42f)
                close()
                moveTo(3f, 8f)
                arcToRelative(3f, 3f, 0f, false, true, 5.4f, -1.8f)
                curveToRelative(0.35f, -0.09f, 0.7f, -0.15f, 1.08f, -0.18f)
                arcToRelative(4f, 4f, 0f, true, false, -5.85f, 5.2f)
                curveToRelative(0.07f, -0.36f, 0.17f, -0.71f, 0.3f, -1.05f)
                arcTo(3f, 3f, 0f, false, true, 3f, 8f)
                close()
                moveToRelative(11f, -4f)
                arcToRelative(4f, 4f, 0f, false, false, -3.48f, 2.02f)
                curveToRelative(0.37f, 0.03f, 0.73f, 0.09f, 1.08f, 0.18f)
                arcToRelative(3f, 3f, 0f, true, true, 4.47f, 3.97f)
                curveToRelative(0.13f, 0.34f, 0.23f, 0.69f, 0.3f, 1.05f)
                arcTo(4f, 4f, 0f, false, false, 14f, 4f)
                close()
                moveToRelative(-8.5f, 8.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveTo(10f, 7f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, -11f)
                close()
                moveToRelative(-1.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.24f)
                lineToRelative(-0.32f, 0.48f)
                arcToRelative(7.65f, 7.65f, 0f, false, false, -1.17f, 2.96f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0.12f)
                curveToRelative(0.1f, -0.9f, 0.56f, -1.82f, 1.02f, -2.54f)
                arcToRelative(11.1f, 11.1f, 0f, false, true, 0.84f, -1.17f)
                lineToRelative(0.01f, -0.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.37f, -0.83f)
                horizontalLineTo(8.5f)
                close()
            }
        }.build()
        return _Lottery20!!
    }

@Suppress("ObjectPropertyName")
private var _Lottery20: ImageVector? = null
