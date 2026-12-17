package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Directions48: ImageVector
    get() {
        if (_Directions48 != null) {
            return _Directions48!!
        }
        _Directions48 = ImageVector.Builder(
            name = "Directions48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.58f, 4.83f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, 8.84f, 0f)
                lineToRelative(14.76f, 14.75f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, 0f, 8.84f)
                lineTo(28.42f, 43.17f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, -8.84f, 0f)
                lineTo(4.83f, 28.42f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, 0f, -8.84f)
                lineTo(19.58f, 4.83f)
                close()
                moveToRelative(7.55f, 8.04f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineTo(28.73f, 18f)
                horizontalLineToRelative(-4.48f)
                arcTo(6.25f, 6.25f, 0f, false, false, 18f, 24.25f)
                verticalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                verticalLineToRelative(-7.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(4.48f)
                lineToRelative(-3.36f, 3.37f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 1.76f, 1.76f)
                lineToRelative(5.5f, -5.5f)
                curveToRelative(0.5f, -0.48f, 0.5f, -1.28f, 0f, -1.76f)
                lineToRelative(-5.5f, -5.5f)
                close()
            }
        }.build()
        return _Directions48!!
    }

@Suppress("ObjectPropertyName")
private var _Directions48: ImageVector? = null
