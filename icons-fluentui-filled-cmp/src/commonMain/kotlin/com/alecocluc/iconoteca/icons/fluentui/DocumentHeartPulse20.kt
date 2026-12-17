package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentHeartPulse20: ImageVector
    get() {
        if (_DocumentHeartPulse20 != null) {
            return _DocumentHeartPulse20!!
        }
        _DocumentHeartPulse20 = ImageVector.Builder(
            name = "DocumentHeartPulse20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(16f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(8.45f)
                lineToRelative(2.43f, -2.43f)
                arcTo(3.85f, 3.85f, 0f, false, false, 6f, 9.66f)
                curveToRelative(-0.6f, -0.41f, -1.3f, -0.63f, -2f, -0.66f)
                verticalLineTo(3.5f)
                curveTo(4f, 2.67f, 4.67f, 2f, 5.5f, 2f)
                horizontalLineTo(10f)
                close()
                moveToRelative(1f, 0.25f)
                verticalLineTo(6.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4.25f)
                lineTo(11f, 2.25f)
                close()
                moveToRelative(-0.83f, 8.58f)
                arcToRelative(2.85f, 2.85f, 0f, false, false, -4.03f, 0f)
                lineToRelative(-0.14f, 0.14f)
                lineToRelative(-0.14f, -0.14f)
                arcTo(2.85f, 2.85f, 0f, false, false, 1f, 13f)
                horizontalLineToRelative(1.7f)
                lineToRelative(0.55f, -0.83f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.54f, 0.06f)
                lineToRelative(0.35f, 0.59f)
                lineToRelative(0.16f, -0.22f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.26f, -0.16f)
                lineToRelative(0.56f, 0.56f)
                horizontalLineTo(11f)
                arcToRelative(2.84f, 2.84f, 0f, false, false, -0.83f, -2.17f)
                close()
                moveToRelative(-4.52f, 7.85f)
                lineTo(2.97f, 16f)
                horizontalLineToRelative(1.58f)
                lineToRelative(0.16f, 0.27f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.49f, 0.13f)
                lineToRelative(0.3f, -0.4f)
                horizontalLineToRelative(1.53f)
                lineToRelative(-2.68f, 2.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                close()
                moveTo(4.5f, 12.5f)
                curveToRelative(0.17f, 0f, 0.33f, 0.1f, 0.42f, 0.24f)
                lineToRelative(1.12f, 1.87f)
                lineTo(7.1f, 13.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.75f, -0.05f)
                lineToRelative(0.86f, 0.85f)
                horizontalLineTo(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, -0.15f)
                lineToRelative(-0.6f, -0.59f)
                lineTo(6.4f, 15.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.83f, -0.04f)
                lineToRelative(-1.1f, -1.83f)
                lineToRelative(-0.55f, 0.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.42f, 0.22f)
                horizontalLineTo(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.23f)
                lineToRelative(0.85f, -1.28f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.43f, -0.22f)
                close()
            }
        }.build()
        return _DocumentHeartPulse20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentHeartPulse20: ImageVector? = null
