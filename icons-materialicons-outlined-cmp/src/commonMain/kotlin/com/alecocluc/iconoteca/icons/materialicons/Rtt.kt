package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Rtt: ImageVector
    get() {
        if (_Rtt != null) {
            return _Rtt!!
        }
        _Rtt = ImageVector.Builder(
            name = "Rtt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.03f, 3f)
                lineToRelative(-1.11f, 7.07f)
                horizontalLineToRelative(2.62f)
                lineToRelative(0.7f, -4.5f)
                horizontalLineToRelative(2.58f)
                lineTo(11.8f, 18.43f)
                horizontalLineTo(9.47f)
                lineTo(9.06f, 21f)
                horizontalLineToRelative(7.27f)
                lineToRelative(0.4f, -2.57f)
                horizontalLineToRelative(-2.35f)
                lineToRelative(2f, -12.86f)
                horizontalLineToRelative(2.58f)
                lineToRelative(-0.71f, 4.5f)
                horizontalLineToRelative(2.65f)
                lineTo(22f, 3f)
                horizontalLineTo(9.03f)
                close()
                moveTo(8f, 5f)
                horizontalLineTo(4f)
                lineToRelative(-0.31f, 2f)
                horizontalLineToRelative(4f)
                lineTo(8f, 5f)
                close()
                moveToRelative(-0.61f, 4f)
                horizontalLineToRelative(-4f)
                lineToRelative(-0.31f, 2f)
                horizontalLineToRelative(4f)
                lineToRelative(0.31f, -2f)
                close()
                moveToRelative(0.92f, 8f)
                horizontalLineToRelative(-6f)
                lineTo(2f, 19f)
                horizontalLineToRelative(6f)
                lineToRelative(0.31f, -2f)
                close()
                moveToRelative(0.62f, -4f)
                horizontalLineToRelative(-6f)
                lineToRelative(-0.31f, 2f)
                horizontalLineToRelative(6.01f)
                lineToRelative(0.3f, -2f)
                close()
            }
        }.build()
        return _Rtt!!
    }

@Suppress("ObjectPropertyName")
private var _Rtt: ImageVector? = null
