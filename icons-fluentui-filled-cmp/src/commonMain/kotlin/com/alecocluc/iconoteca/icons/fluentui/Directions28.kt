package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Directions28: ImageVector
    get() {
        if (_Directions28 != null) {
            return _Directions28!!
        }
        _Directions28 = ImageVector.Builder(
            name = "Directions28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.35f, 2.1f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 5.3f, 0f)
                lineToRelative(9.25f, 9.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 0f, 5.3f)
                lineToRelative(-9.25f, 9.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -5.3f, 0f)
                lineTo(2.1f, 16.65f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 0f, -5.3f)
                lineToRelative(9.25f, -9.25f)
                close()
                moveToRelative(4.43f, 5.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineTo(16.44f, 10f)
                horizontalLineToRelative(-2.7f)
                arcTo(3.75f, 3.75f, 0f, false, false, 10f, 13.75f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(2.69f)
                lineToRelative(-1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(3f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.06f)
                lineToRelative(-3f, -3f)
                close()
            }
        }.build()
        return _Directions28!!
    }

@Suppress("ObjectPropertyName")
private var _Directions28: ImageVector? = null
