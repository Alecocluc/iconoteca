package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LightbulbCheckmark24: ImageVector
    get() {
        if (_LightbulbCheckmark24 != null) {
            return _LightbulbCheckmark24!!
        }
        _LightbulbCheckmark24 = ImageVector.Builder(
            name = "LightbulbCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-2.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(16.5f, 7.79f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveTo(17.5f, 13f)
                curveToRelative(0.24f, 0f, 0.48f, -0.01f, 0.71f, -0.04f)
                curveToRelative(-0.44f, 0.74f, -1.01f, 1.45f, -1.73f, 2.13f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.07f, 0.13f)
                lineToRelative(-0.52f, 2.28f)
                horizontalLineTo(8.1f)
                lineToRelative(-0.52f, -2.28f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.07f, -0.13f)
                curveToRelative(-1.83f, -1.75f, -2.77f, -3.7f, -2.77f, -5.84f)
                arcToRelative(7.25f, 7.25f, 0f, false, true, 8.02f, -7.2f)
                arcTo(6.5f, 6.5f, 0f, false, false, 17.5f, 13f)
                close()
                moveToRelative(-1.96f, 6f)
                lineToRelative(-0.3f, 1.26f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -2.01f, 1.73f)
                lineToRelative(-0.17f, 0.01f)
                horizontalLineToRelative(-2.12f)
                curveToRelative(-0.99f, 0f, -1.85f, -0.64f, -2.14f, -1.58f)
                lineToRelative(-0.05f, -0.16f)
                lineTo(8.46f, 19f)
                horizontalLineToRelative(7.08f)
                close()
            }
        }.build()
        return _LightbulbCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbCheckmark24: ImageVector? = null
