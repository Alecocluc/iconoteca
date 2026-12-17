package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Headphones48: ImageVector
    get() {
        if (_Headphones48 != null) {
            return _Headphones48!!
        }
        _Headphones48 = ImageVector.Builder(
            name = "Headphones48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 6.5f)
                arcTo(17.5f, 17.5f, 0f, false, false, 6.5f, 24f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(9.25f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-6f)
                arcTo(5.75f, 5.75f, 0f, false, true, 4f, 38.25f)
                verticalLineTo(24f)
                arcToRelative(20f, 20f, 0f, true, true, 40f, 0f)
                verticalLineToRelative(14.25f)
                arcTo(5.75f, 5.75f, 0f, false, true, 38.25f, 44f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-13.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(9.25f)
                verticalLineToRelative(-4f)
                arcTo(17.5f, 17.5f, 0f, false, false, 24f, 6.5f)
                close()
                moveToRelative(17.5f, 24f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(4.75f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(30.5f)
                close()
                moveToRelative(-35f, 0f)
                verticalLineToRelative(7.75f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(4.75f)
                verticalLineToRelative(-11f)
                horizontalLineToRelative(-8f)
                close()
            }
        }.build()
        return _Headphones48!!
    }

@Suppress("ObjectPropertyName")
private var _Headphones48: ImageVector? = null
