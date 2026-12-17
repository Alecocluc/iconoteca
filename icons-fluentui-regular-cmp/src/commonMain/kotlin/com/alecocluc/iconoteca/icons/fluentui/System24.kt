package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.System24: ImageVector
    get() {
        if (_System24 != null) {
            return _System24!!
        }
        _System24 = ImageVector.Builder(
            name = "System24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 5f)
                horizontalLineToRelative(14.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22f, 7.75f)
                verticalLineToRelative(8.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 19.25f, 19f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 16.25f)
                verticalLineToRelative(-8.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 5f)
                close()
                moveToRelative(0f, 1.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(14.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(4.75f)
                close()
            }
        }.build()
        return _System24!!
    }

@Suppress("ObjectPropertyName")
private var _System24: ImageVector? = null
