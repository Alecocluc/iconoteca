package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cube48: ImageVector
    get() {
        if (_Cube48 != null) {
            return _Cube48!!
        }
        _Cube48 = ImageVector.Builder(
            name = "Cube48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.68f, 5.33f)
                curveToRelative(1.49f, -0.6f, 3.15f, -0.6f, 4.64f, 0f)
                lineToRelative(15f, 6f)
                arcTo(4.25f, 4.25f, 0f, false, true, 44f, 15.29f)
                verticalLineToRelative(17.44f)
                curveToRelative(0f, 1.74f, -1.06f, 3.3f, -2.67f, 3.94f)
                lineToRelative(-15f, 6f)
                curveToRelative(-1.5f, 0.6f, -3.16f, 0.6f, -4.65f, 0f)
                lineToRelative(-15f, -6f)
                arcTo(4.25f, 4.25f, 0f, false, true, 4f, 32.72f)
                verticalLineTo(15.28f)
                curveToRelative(0f, -1.74f, 1.06f, -3.3f, 2.67f, -3.94f)
                lineToRelative(15f, -6f)
                close()
                moveToRelative(-7.43f, 10.28f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1f, 2.28f)
                lineToRelative(9.5f, 4.18f)
                verticalLineToRelative(9.18f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-9.18f)
                lineToRelative(9.5f, -4.18f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1f, -2.28f)
                lineTo(24f, 19.88f)
                lineToRelative(-9.75f, -4.27f)
                close()
            }
        }.build()
        return _Cube48!!
    }

@Suppress("ObjectPropertyName")
private var _Cube48: ImageVector? = null
