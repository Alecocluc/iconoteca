package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Odnoklassniki: ImageVector
    get() {
        if (_Odnoklassniki != null) {
            return _Odnoklassniki!!
        }
        _Odnoklassniki = ImageVector.Builder(
            name = "Odnoklassniki",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcToRelative(6.2f, 6.2f, 0f, false, false, -6.194f, 6.195f)
                arcToRelative(6.2f, 6.2f, 0f, false, false, 6.195f, 6.192f)
                arcToRelative(6.2f, 6.2f, 0f, false, false, 6.193f, -6.192f)
                arcTo(6.2f, 6.2f, 0f, false, false, 12.001f, 0f)
                close()
                moveToRelative(0f, 3.63f)
                arcToRelative(2.567f, 2.567f, 0f, false, true, 2.565f, 2.565f)
                arcToRelative(2.568f, 2.568f, 0f, false, true, -2.564f, 2.564f)
                arcToRelative(2.568f, 2.568f, 0f, false, true, -2.565f, -2.564f)
                arcToRelative(2.567f, 2.567f, 0f, false, true, 2.565f, -2.564f)
                close()
                moveTo(6.807f, 12.6f)
                arcToRelative(1.814f, 1.814f, 0f, false, false, -0.91f, 3.35f)
                arcToRelative(11.611f, 11.611f, 0f, false, false, 3.597f, 1.49f)
                lineToRelative(-3.462f, 3.463f)
                arcToRelative(1.815f, 1.815f, 0f, false, false, 2.567f, 2.566f)
                lineTo(12f, 20.066f)
                lineToRelative(3.405f, 3.403f)
                arcToRelative(1.813f, 1.813f, 0f, false, false, 2.564f, 0f)
                curveToRelative(0.71f, -0.709f, 0.71f, -1.858f, 0f, -2.566f)
                lineToRelative(-3.462f, -3.462f)
                arcToRelative(11.593f, 11.593f, 0f, false, false, 3.596f, -1.49f)
                arcToRelative(1.814f, 1.814f, 0f, true, false, -1.932f, -3.073f)
                arcToRelative(7.867f, 7.867f, 0f, false, true, -8.34f, 0f)
                curveToRelative(-0.318f, -0.2f, -0.674f, -0.29f, -1.024f, -0.278f)
                close()
            }
        }.build()
        return _Odnoklassniki!!
    }

@Suppress("ObjectPropertyName")
private var _Odnoklassniki: ImageVector? = null
