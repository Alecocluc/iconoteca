package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AddStarburst16: ImageVector
    get() {
        if (_AddStarburst16 != null) {
            return _AddStarburst16!!
        }
        _AddStarburst16 = ImageVector.Builder(
            name = "AddStarburst16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 0.02f)
                curveToRelative(0.16f, 0f, 0.3f, 0.07f, 0.4f, 0.2f)
                lineToRelative(1.3f, 1.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.53f, 0.17f)
                lineToRelative(2.03f, -0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.64f, 0.47f)
                lineToRelative(0.06f, 2.12f)
                curveToRelative(0.01f, 0.2f, 0.14f, 0.39f, 0.34f, 0.45f)
                lineToRelative(1.99f, 0.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.24f, 0.75f)
                lineToRelative(-1.19f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.56f)
                lineToRelative(1.2f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.25f, 0.75f)
                lineToRelative(-2f, 0.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.33f, 0.45f)
                lineToRelative(-0.06f, 2.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.64f, 0.46f)
                lineToRelative(-2.03f, -0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.53f, 0.18f)
                lineTo(8.4f, 15.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.79f, 0f)
                lineToRelative(-1.3f, -1.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.53f, -0.17f)
                lineToRelative(-2.03f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.64f, -0.47f)
                lineToRelative(-0.06f, -2.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.33f, -0.45f)
                lineToRelative(-2f, -0.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.24f, -0.75f)
                lineToRelative(1.2f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.56f)
                lineTo(0.47f, 5.97f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.24f, -0.75f)
                lineToRelative(2f, -0.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.33f, -0.45f)
                lineToRelative(0.06f, -2.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.64f, -0.46f)
                lineToRelative(2.03f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.54f, -0.18f)
                lineTo(7.6f, 0.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, -0.2f)
                close()
                moveTo(8f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(8.5f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(8.5f)
                verticalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _AddStarburst16!!
    }

@Suppress("ObjectPropertyName")
private var _AddStarburst16: ImageVector? = null
