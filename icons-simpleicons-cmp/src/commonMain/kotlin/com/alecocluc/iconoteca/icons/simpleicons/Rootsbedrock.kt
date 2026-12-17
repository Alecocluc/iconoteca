package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Rootsbedrock: ImageVector
    get() {
        if (_Rootsbedrock != null) {
            return _Rootsbedrock!!
        }
        _Rootsbedrock = ImageVector.Builder(
            name = "Rootsbedrock",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.4f, 0f)
                lineTo(0f, 0.4f)
                verticalLineToRelative(5.2f)
                lineToRelative(0.343f, 0.343f)
                lineToRelative(11.314f, -1.886f)
                lineTo(12f, 4.4f)
                verticalLineTo(8f)
                lineToRelative(11.52f, -1.92f)
                lineToRelative(0.48f, -0.48f)
                verticalLineTo(0.4f)
                lineToRelative(-0.4f, -0.4f)
                close()
                moveToRelative(0.08f, 9.92f)
                lineTo(0f, 10.4f)
                verticalLineToRelative(3.2f)
                lineToRelative(0.343f, 0.343f)
                lineTo(12f, 12f)
                verticalLineTo(8f)
                close()
                moveTo(12f, 12f)
                verticalLineToRelative(4f)
                lineToRelative(11.52f, -1.92f)
                lineToRelative(0.48f, -0.48f)
                verticalLineToRelative(-3.2f)
                lineToRelative(-0.343f, -0.343f)
                close()
                moveTo(0.48f, 17.92f)
                lineTo(0f, 18.4f)
                verticalLineToRelative(5.2f)
                lineToRelative(0.4f, 0.4f)
                horizontalLineToRelative(23.2f)
                lineToRelative(0.4f, -0.4f)
                verticalLineToRelative(-5.2f)
                lineToRelative(-0.343f, -0.343f)
                lineToRelative(-11.314f, 1.886f)
                lineTo(12f, 19.6f)
                verticalLineTo(16f)
                lineTo(0.48f, 17.92f)
                close()
            }
        }.build()
        return _Rootsbedrock!!
    }

@Suppress("ObjectPropertyName")
private var _Rootsbedrock: ImageVector? = null
