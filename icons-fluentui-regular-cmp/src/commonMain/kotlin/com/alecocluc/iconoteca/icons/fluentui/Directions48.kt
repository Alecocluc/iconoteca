package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Directions48: ImageVector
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
                moveToRelative(7.08f, 1.77f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -5.3f, 0f)
                lineTo(6.6f, 21.35f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 0f, 5.3f)
                lineToRelative(14.75f, 14.76f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 5.3f, 0f)
                lineToRelative(14.76f, -14.76f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 0f, -5.3f)
                lineTo(26.66f, 6.6f)
                close()
                moveToRelative(-1.3f, 6.27f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.77f, 0f)
                lineToRelative(5.5f, 5.5f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineToRelative(-5.5f, 5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.76f, -1.76f)
                lineToRelative(3.36f, -3.37f)
                horizontalLineToRelative(-4.48f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.5f, 0f)
                verticalLineToRelative(-7.5f)
                curveTo(18f, 20.8f, 20.8f, 18f, 24.25f, 18f)
                horizontalLineToRelative(4.48f)
                lineToRelative(-3.36f, -3.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                close()
            }
        }.build()
        return _Directions48!!
    }

@Suppress("ObjectPropertyName")
private var _Directions48: ImageVector? = null
