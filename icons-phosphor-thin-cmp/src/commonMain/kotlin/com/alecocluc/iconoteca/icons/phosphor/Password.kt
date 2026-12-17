package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Password: ImageVector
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
                moveTo(44f, 56f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(89.2f, 58.31f)
                lineTo(108f, 122.49f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(26.49f)
                lineToRelative(-25.2f, -8.18f)
                arcToRelative(4f, 4f, 0f, true, false, -2.47f, 7.61f)
                lineToRelative(25.2f, 8.18f)
                lineTo(82f, 151.54f)
                arcToRelative(4f, 4f, 0f, true, false, 6.47f, 4.7f)
                lineTo(104f, 134.81f)
                lineToRelative(15.57f, 21.43f)
                arcToRelative(4f, 4f, 0f, false, false, 3.24f, 1.65f)
                arcToRelative(4f, 4f, 0f, false, false, 3.23f, -6.35f)
                lineTo(110.47f, 130.1f)
                lineToRelative(25.2f, -8.18f)
                arcToRelative(4f, 4f, 0f, false, false, -2.47f, -7.61f)
                close()
                moveToRelative(101f, 2.57f)
                arcToRelative(4f, 4f, 0f, false, false, -5f, -2.57f)
                lineTo(204f, 122.49f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(26.49f)
                lineToRelative(-25.2f, -8.18f)
                arcToRelative(4f, 4f, 0f, false, false, -2.47f, 7.61f)
                lineToRelative(25.2f, 8.18f)
                lineTo(178f, 151.54f)
                arcToRelative(4f, 4f, 0f, true, false, 6.47f, 4.7f)
                lineTo(200f, 134.81f)
                lineToRelative(15.57f, 21.43f)
                arcToRelative(4f, 4f, 0f, false, false, 3.24f, 1.65f)
                arcToRelative(4f, 4f, 0f, false, false, 3.23f, -6.35f)
                lineTo(206.47f, 130.1f)
                lineToRelative(25.2f, -8.18f)
                arcTo(4f, 4f, 0f, false, false, 234.24f, 116.88f)
                close()
            }
        }.build()
        return _Password!!
    }

@Suppress("ObjectPropertyName")
private var _Password: ImageVector? = null
