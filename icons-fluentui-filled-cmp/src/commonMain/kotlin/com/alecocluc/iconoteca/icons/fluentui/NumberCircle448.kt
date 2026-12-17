package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberCircle448: ImageVector
    get() {
        if (_NumberCircle448 != null) {
            return _NumberCircle448!!
        }
        _NumberCircle448 = ImageVector.Builder(
            name = "NumberCircle448",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 44f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, -40f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 40f)
                close()
                moveToRelative(3.5f, -29.42f)
                verticalLineTo(27.5f)
                horizontalLineToRelative(2.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(27.5f)
                verticalLineToRelative(2.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(30f)
                horizontalLineToRelative(-8.44f)
                arcToRelative(1.55f, 1.55f, 0f, false, true, -1.3f, -2.4f)
                lineToRelative(9.21f, -13.93f)
                arcToRelative(1.65f, 1.65f, 0f, false, true, 3.03f, 0.91f)
                close()
                moveTo(25f, 17.41f)
                verticalLineTo(27.5f)
                horizontalLineToRelative(-6.67f)
                lineTo(25f, 17.4f)
                close()
            }
        }.build()
        return _NumberCircle448!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle448: ImageVector? = null
