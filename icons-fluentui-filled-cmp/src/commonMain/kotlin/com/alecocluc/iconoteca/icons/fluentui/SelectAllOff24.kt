package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SelectAllOff24: ImageVector
    get() {
        if (_SelectAllOff24 != null) {
            return _SelectAllOff24!!
        }
        _SelectAllOff24 = ImageVector.Builder(
            name = "SelectAllOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(9.5f)
                curveTo(3f, 17.55f, 4.46f, 19f, 6.25f, 19f)
                horizontalLineToRelative(9.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-9.5f)
                curveTo(19f, 4.45f, 17.54f, 3f, 15.75f, 3f)
                horizontalLineToRelative(-9.5f)
                close()
                moveToRelative(3f, 18.5f)
                curveToRelative(-1.16f, 0f, -2.17f, -0.6f, -2.75f, -1.5f)
                horizontalLineToRelative(9.74f)
                arcTo(3.75f, 3.75f, 0f, false, false, 20f, 16.25f)
                verticalLineTo(6.5f)
                curveToRelative(0.9f, 0.58f, 1.5f, 1.59f, 1.5f, 2.74f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 2.9f, -2.35f, 5.26f, -5.25f, 5.26f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _SelectAllOff24!!
    }

@Suppress("ObjectPropertyName")
private var _SelectAllOff24: ImageVector? = null
