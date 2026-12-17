package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LightbulbCheckmark32: ImageVector
    get() {
        if (_LightbulbCheckmark32 != null) {
            return _LightbulbCheckmark32!!
        }
        _LightbulbCheckmark32 = ImageVector.Builder(
            name = "LightbulbCheckmark32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.5f, 1f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveToRelative(4.53f, 4.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-4.72f, 4.72f)
                lineToRelative(-1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(5.25f, -5.25f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                close()
                moveTo(16f, 2f)
                curveToRelative(0.4f, 0f, 0.8f, 0.02f, 1.2f, 0.07f)
                arcToRelative(9f, 9f, 0f, false, false, 7.18f, 15.39f)
                curveToRelative(-0.49f, 0.75f, -1.08f, 1.43f, -1.74f, 2.02f)
                curveToRelative(-0.35f, 0.3f, -0.57f, 0.65f, -0.64f, 0.99f)
                lineTo(21.18f, 24f)
                horizontalLineTo(10.82f)
                lineTo(10f, 20.47f)
                curveToRelative(-0.07f, -0.34f, -0.3f, -0.68f, -0.64f, -0.99f)
                arcTo(10f, 10f, 0f, false, true, 16f, 2f)
                close()
                moveToRelative(-4.72f, 24f)
                lineToRelative(0.3f, 1.29f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.4f, 2.71f)
                horizontalLineToRelative(2.03f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.41f, -2.71f)
                lineToRelative(0.3f, -1.29f)
                horizontalLineToRelative(-9.44f)
                close()
            }
        }.build()
        return _LightbulbCheckmark32!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbCheckmark32: ImageVector? = null
