package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Box48: ImageVector
    get() {
        if (_Box48 != null) {
            return _Box48!!
        }
        _Box48 = ImageVector.Builder(
            name = "Box48",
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
                verticalLineToRelative(22.39f)
                arcToRelative(6.24f, 6.24f, 0f, false, true, -1.07f, -0.32f)
                lineToRelative(-15f, -6f)
                arcTo(4.25f, 4.25f, 0f, false, true, 4f, 33.21f)
                verticalLineTo(14.78f)
                close()
                moveToRelative(22.32f, 28.39f)
                curveToRelative(-0.35f, 0.14f, -0.7f, 0.24f, -1.07f, 0.32f)
                verticalLineToRelative(-22.4f)
                lineToRelative(18.6f, -7.43f)
                curveToRelative(0.1f, 0.36f, 0.15f, 0.73f, 0.15f, 1.12f)
                verticalLineToRelative(18.44f)
                curveToRelative(0f, 1.74f, -1.06f, 3.3f, -2.67f, 3.94f)
                lineToRelative(-15f, 6f)
                close()
            }
        }.build()
        return _Box48!!
    }

@Suppress("ObjectPropertyName")
private var _Box48: ImageVector? = null
