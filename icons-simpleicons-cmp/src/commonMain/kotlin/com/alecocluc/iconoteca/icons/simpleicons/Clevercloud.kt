package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Clevercloud: ImageVector
    get() {
        if (_Clevercloud != null) {
            return _Clevercloud!!
        }
        _Clevercloud = ImageVector.Builder(
            name = "Clevercloud",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.823f, 11.139f)
                lineTo(11.253f, 0f)
                lineTo(1.608f, 5.57f)
                close()
                moveTo(1.235f, 6.646f)
                verticalLineToRelative(10.708f)
                lineTo(4.325f, 12f)
                close()
                moveTo(12f, 23.57f)
                lineToRelative(6.43f, -11.14f)
                horizontalLineTo(5.57f)
                close()
                moveTo(12f, 0.43f)
                lineTo(5.57f, 11.57f)
                horizontalLineToRelative(12.86f)
                close()
                moveToRelative(10.764f, 16.924f)
                verticalLineTo(6.646f)
                lineTo(19.674f, 12f)
                close()
                moveToRelative(0.001f, 0.862f)
                lineToRelative(-0.374f, 0.215f)
                lineToRelative(-3.215f, -5.57f)
                lineTo(12.746f, 24f)
                close()
                moveToRelative(0f, -12.431f)
                lineTo(12.745f, 0f)
                lineToRelative(6.431f, 11.139f)
                lineToRelative(3.215f, -5.57f)
                close()
                moveTo(1.235f, 18.216f)
                lineTo(11.254f, 24f)
                lineToRelative(-6.43f, -11.138f)
                lineToRelative(-3.216f, 5.569f)
                close()
            }
        }.build()
        return _Clevercloud!!
    }

@Suppress("ObjectPropertyName")
private var _Clevercloud: ImageVector? = null
