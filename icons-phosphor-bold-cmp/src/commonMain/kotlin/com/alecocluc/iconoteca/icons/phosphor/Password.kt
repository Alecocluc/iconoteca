package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Password: ImageVector
    get() {
        if (_Password != null) {
            return _Password!!
        }
        _Password = ImageVector.Builder(
            name = "Password",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(48f, 56f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(82.73f, 50.7f)
                lineTo(116f, 111.48f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(15.48f)
                lineTo(77.27f, 106.7f)
                arcToRelative(12f, 12f, 0f, true, false, -7.41f, 22.82f)
                lineToRelative(14.72f, 4.79f)
                lineToRelative(-9.1f, 12.52f)
                arcTo(12f, 12f, 0f, true, false, 94.9f, 160.94f)
                lineToRelative(9.1f, -12.52f)
                lineToRelative(9.1f, 12.52f)
                arcToRelative(12f, 12f, 0f, true, false, 19.42f, -14.11f)
                lineToRelative(-9.1f, -12.52f)
                lineToRelative(14.72f, -4.79f)
                arcToRelative(12f, 12f, 0f, true, false, -7.41f, -22.82f)
                close()
                moveToRelative(111.12f, 7.7f)
                arcToRelative(12f, 12f, 0f, false, false, -15.12f, -7.7f)
                lineTo(212f, 111.48f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(15.48f)
                lineToRelative(-14.73f, -4.78f)
                arcToRelative(12f, 12f, 0f, true, false, -7.41f, 22.82f)
                lineToRelative(14.72f, 4.79f)
                lineToRelative(-9.1f, 12.52f)
                arcToRelative(12f, 12f, 0f, true, false, 19.42f, 14.11f)
                lineToRelative(9.1f, -12.52f)
                lineToRelative(9.1f, 12.52f)
                arcToRelative(12f, 12f, 0f, true, false, 19.42f, -14.11f)
                lineToRelative(-9.1f, -12.52f)
                lineToRelative(14.72f, -4.79f)
                arcTo(12f, 12f, 0f, false, false, 241.85f, 114.4f)
                close()
            }
        }.build()
        return _Password!!
    }

@Suppress("ObjectPropertyName")
private var _Password: ImageVector? = null
