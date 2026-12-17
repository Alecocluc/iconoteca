package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Presenter28: ImageVector
    get() {
        if (_Presenter28 != null) {
            return _Presenter28!!
        }
        _Presenter28 = ImageVector.Builder(
            name = "Presenter28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.25f, 14f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.51f, 1.3f)
                lineTo(19f, 20.65f)
                verticalLineToRelative(2.6f)
                arcTo(2.75f, 2.75f, 0f, false, true, 16.25f, 26f)
                horizontalLineToRelative(-4.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 9f, 23.25f)
                verticalLineToRelative(-2.6f)
                lineTo(3.24f, 15.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.51f, -1.3f)
                horizontalLineToRelative(20.5f)
                close()
                moveToRelative(-8f, -3.5f)
                curveToRelative(1.44f, 0f, 2.61f, 1.1f, 2.74f, 2.5f)
                horizontalLineTo(9.02f)
                curveToRelative(0.12f, -1.4f, 1.3f, -2.5f, 2.73f, -2.5f)
                horizontalLineToRelative(4.5f)
                close()
                moveTo(14f, 2f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, -7f)
                close()
            }
        }.build()
        return _Presenter28!!
    }

@Suppress("ObjectPropertyName")
private var _Presenter28: ImageVector? = null
