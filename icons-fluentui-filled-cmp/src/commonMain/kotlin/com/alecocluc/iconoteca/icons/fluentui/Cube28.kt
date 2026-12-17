package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cube28: ImageVector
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
                moveTo(12.8f, 2.73f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 2.4f, 0f)
                lineToRelative(8.76f, 3.5f)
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
                moveTo(8.04f, 9.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.6f, 1.37f)
                lineToRelative(5.8f, 2.55f)
                verticalLineToRelative(6.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(13f)
                lineToRelative(5.8f, -2.55f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.6f, -1.37f)
                lineTo(14f, 11.7f)
                lineTo(8.05f, 9.07f)
                close()
            }
        }.build()
        return _Cube28!!
    }

@Suppress("ObjectPropertyName")
private var _Cube28: ImageVector? = null
