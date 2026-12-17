package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Shapes48: ImageVector
    get() {
        if (_Shapes48 != null) {
            return _Shapes48!!
        }
        _Shapes48 = ImageVector.Builder(
            name = "Shapes48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.25f, 15.5f)
                horizontalLineToRelative(7.6f)
                arcTo(13.5f, 13.5f, 0f, true, false, 15.5f, 30.85f)
                verticalLineToRelative(-7.6f)
                arcToRelative(7.75f, 7.75f, 0f, false, true, 7.75f, -7.75f)
                close()
                moveToRelative(0f, 2.5f)
                arcTo(5.25f, 5.25f, 0f, false, false, 18f, 23.25f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 2.9f, 2.35f, 5.25f, 5.25f, 5.25f)
                horizontalLineToRelative(15.5f)
                curveToRelative(2.9f, 0f, 5.25f, -2.35f, 5.25f, -5.25f)
                verticalLineToRelative(-15.5f)
                curveToRelative(0f, -2.9f, -2.35f, -5.25f, -5.25f, -5.25f)
                horizontalLineToRelative(-15.5f)
                close()
            }
        }.build()
        return _Shapes48!!
    }

@Suppress("ObjectPropertyName")
private var _Shapes48: ImageVector? = null
