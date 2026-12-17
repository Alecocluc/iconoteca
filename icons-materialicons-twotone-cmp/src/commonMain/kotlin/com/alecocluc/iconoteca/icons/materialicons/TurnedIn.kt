package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.TurnedIn: ImageVector
    get() {
        if (_TurnedIn != null) {
            return _TurnedIn!!
        }
        _TurnedIn = ImageVector.Builder(
            name = "TurnedIn",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 3f)
                horizontalLineTo(7f)
                curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
                lineTo(5f, 21f)
                lineToRelative(7f, -3f)
                lineToRelative(7f, 3f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 14.97f)
                lineToRelative(-4.21f, -1.81f)
                lineToRelative(-0.79f, -0.34f)
                lineToRelative(-0.79f, 0.34f)
                lineTo(7f, 17.97f)
                verticalLineTo(5f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(12.97f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(7f, 17.97f)
                lineToRelative(4.21f, -1.81f)
                lineToRelative(0.79f, -0.34f)
                lineToRelative(0.79f, 0.34f)
                lineTo(17f, 17.97f)
                verticalLineTo(5f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _TurnedIn!!
    }

@Suppress("ObjectPropertyName")
private var _TurnedIn: ImageVector? = null
