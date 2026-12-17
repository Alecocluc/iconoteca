package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cube28: ImageVector
    get() {
        if (_Cube28 != null) {
            return _Cube28!!
        }
        _Cube28 = ImageVector.Builder(
            name = "Cube28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.65f, 4.13f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -1.3f, 0f)
                lineTo(4.6f, 7.63f)
                curveToRelative(-0.66f, 0.26f, -1.1f, 0.9f, -1.1f, 1.62f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.72f, 0.44f, 1.37f, 1.1f, 1.63f)
                lineToRelative(8.75f, 3.5f)
                curveToRelative(0.42f, 0.17f, 0.88f, 0.17f, 1.3f, 0f)
                lineToRelative(8.75f, -3.5f)
                curveToRelative(0.66f, -0.26f, 1.1f, -0.9f, 1.1f, -1.62f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.72f, -0.44f, -1.37f, -1.1f, -1.63f)
                lineToRelative(-8.75f, -3.5f)
                close()
                moveToRelative(-1.86f, -1.4f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 2.42f, 0f)
                lineToRelative(8.75f, 3.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 26f, 9.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 1.34f, -0.8f, 2.53f, -2.04f, 3.02f)
                lineToRelative(-8.75f, 3.5f)
                curveToRelative(-0.78f, 0.31f, -1.64f, 0.31f, -2.42f, 0f)
                lineToRelative(-8.75f, -3.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 18.76f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -1.34f, 0.8f, -2.53f, 2.04f, -3.03f)
                lineToRelative(8.75f, -3.5f)
                close()
                moveTo(7.06f, 9.46f)
                curveToRelative(0.17f, -0.38f, 0.61f, -0.56f, 1f, -0.39f)
                lineTo(14f, 11.7f)
                lineToRelative(5.95f, -2.62f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.6f, 1.37f)
                lineTo(14.75f, 13f)
                verticalLineToRelative(6.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(13f)
                lineToRelative(-5.8f, -2.55f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.39f, -0.98f)
                close()
            }
        }.build()
        return _Cube28!!
    }

@Suppress("ObjectPropertyName")
private var _Cube28: ImageVector? = null
