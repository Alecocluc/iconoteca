package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Password: ImageVector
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
                moveTo(46f, 56f)
                verticalLineTo(200f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(86.58f, 56.41f)
                lineTo(110f, 119.74f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(23.74f)
                lineToRelative(-22.58f, -7.33f)
                arcToRelative(6f, 6f, 0f, true, false, -3.71f, 11.41f)
                lineToRelative(22.58f, 7.33f)
                lineToRelative(-14f, 19.21f)
                arcToRelative(6f, 6f, 0f, true, false, 9.7f, 7.06f)
                lineToRelative(14f, -19.21f)
                lineToRelative(14f, 19.21f)
                arcToRelative(6f, 6f, 0f, false, false, 9.7f, -7.06f)
                lineToRelative(-14f, -19.21f)
                lineToRelative(22.58f, -7.33f)
                arcToRelative(6f, 6f, 0f, true, false, -3.71f, -11.41f)
                close()
                moveToRelative(103.56f, 3.85f)
                arcToRelative(6f, 6f, 0f, false, false, -7.56f, -3.85f)
                lineTo(206f, 119.74f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(23.74f)
                lineToRelative(-22.58f, -7.33f)
                arcToRelative(6f, 6f, 0f, true, false, -3.71f, 11.41f)
                lineToRelative(22.58f, 7.33f)
                lineToRelative(-13.95f, 19.21f)
                arcToRelative(6f, 6f, 0f, true, false, 9.7f, 7.06f)
                lineToRelative(14f, -19.21f)
                lineToRelative(14f, 19.21f)
                arcToRelative(6f, 6f, 0f, false, false, 9.7f, -7.06f)
                lineToRelative(-13.95f, -19.21f)
                lineToRelative(22.58f, -7.33f)
                arcTo(6f, 6f, 0f, false, false, 236.14f, 116.26f)
                close()
            }
        }.build()
        return _Password!!
    }

@Suppress("ObjectPropertyName")
private var _Password: ImageVector? = null
