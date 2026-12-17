package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Serverless: ImageVector
    get() {
        if (_Serverless != null) {
            return _Serverless!!
        }
        _Serverless = ImageVector.Builder(
            name = "Serverless",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 17.57f)
                horizontalLineToRelative(4.248f)
                lineToRelative(-1.316f, 3.974f)
                horizontalLineTo(0f)
                close()
                moveToRelative(0f, -7.557f)
                horizontalLineToRelative(6.75f)
                lineToRelative(-1.316f, 3.974f)
                horizontalLineTo(0f)
                close()
                moveToRelative(0f, -7.557f)
                horizontalLineToRelative(9.252f)
                lineTo(7.936f, 6.431f)
                horizontalLineTo(0f)
                close()
                moveToRelative(13.44f, 0f)
                horizontalLineTo(24f)
                verticalLineToRelative(3.975f)
                horizontalLineTo(12.123f)
                close()
                moveTo(9.62f, 13.987f)
                lineToRelative(1.317f, -3.974f)
                horizontalLineTo(24f)
                verticalLineToRelative(3.974f)
                close()
                moveTo(8.436f, 17.57f)
                horizontalLineTo(24f)
                verticalLineToRelative(3.975f)
                horizontalLineTo(7.119f)
                close()
            }
        }.build()
        return _Serverless!!
    }

@Suppress("ObjectPropertyName")
private var _Serverless: ImageVector? = null
