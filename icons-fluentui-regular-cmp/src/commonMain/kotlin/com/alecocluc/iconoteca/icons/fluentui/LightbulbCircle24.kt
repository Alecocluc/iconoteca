package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LightbulbCircle24: ImageVector
    get() {
        if (_LightbulbCircle24 != null) {
            return _LightbulbCircle24!!
        }
        _LightbulbCircle24 = ImageVector.Builder(
            name = "LightbulbCircle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, 0f, 17f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, -17f)
                close()
                moveToRelative(0f, 1.7f)
                arcToRelative(5f, 5f, 0f, false, true, 3.11f, 8.92f)
                lineToRelative(0.03f, -0.03f)
                lineToRelative(-0.76f, 3.37f)
                arcToRelative(1.73f, 1.73f, 0f, false, true, -1.38f, 1.3f)
                lineToRelative(-0.15f, 0.03f)
                horizontalLineTo(11.3f)
                curveToRelative(-0.74f, 0f, -1.39f, -0.45f, -1.64f, -1.18f)
                lineToRelative(-0.05f, -0.16f)
                lineToRelative(-0.76f, -3.36f)
                lineToRelative(-0.16f, -0.13f)
                arcToRelative(5f, 5f, 0f, false, true, -1.67f, -3.23f)
                lineTo(7f, 10.47f)
                lineTo(7f, 10.2f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                close()
                moveTo(13.17f, 16f)
                horizontalLineToRelative(-2.34f)
                lineToRelative(0.24f, 1.08f)
                lineToRelative(0.02f, 0.07f)
                curveToRelative(0.03f, 0.09f, 0.12f, 0.15f, 0.22f, 0.15f)
                horizontalLineTo(12.72f)
                curveToRelative(0.1f, -0.01f, 0.17f, -0.09f, 0.2f, -0.18f)
                lineToRelative(0.25f, -1.12f)
                close()
                moveTo(12f, 6.7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.5f, 3.48f)
                verticalLineToRelative(0.23f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 1.46f, 2.64f)
                curveToRelative(0.15f, 0.1f, 0.26f, 0.26f, 0.3f, 0.44f)
                lineToRelative(0.23f, 1.01f)
                horizontalLineToRelative(3.02f)
                lineToRelative(0.23f, -1f)
                curveToRelative(0.03f, -0.14f, 0.1f, -0.27f, 0.2f, -0.37f)
                lineToRelative(0.08f, -0.07f)
                lineToRelative(0.17f, -0.13f)
                arcTo(3.5f, 3.5f, 0f, false, false, 12f, 6.7f)
                close()
            }
        }.build()
        return _LightbulbCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbCircle24: ImageVector? = null
