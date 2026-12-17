package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Timer48: ImageVector
    get() {
        if (_Timer48 != null) {
            return _Timer48!!
        }
        _Timer48 = ImageVector.Builder(
            name = "Timer48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 6.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-9.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveToRelative(4.75f, 20.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(9.5f)
                close()
                moveTo(24f, 10f)
                arcToRelative(17f, 17f, 0f, true, false, 0f, 34f)
                arcToRelative(17f, 17f, 0f, false, false, 0f, -34f)
                close()
                moveTo(9.5f, 27f)
                arcToRelative(14.5f, 14.5f, 0f, true, true, 29f, 0f)
                arcToRelative(14.5f, 14.5f, 0f, false, true, -29f, 0f)
                close()
                moveToRelative(28.63f, -16.63f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, 1.76f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineToRelative(-2.5f, -2.5f)
                close()
            }
        }.build()
        return _Timer48!!
    }

@Suppress("ObjectPropertyName")
private var _Timer48: ImageVector? = null
