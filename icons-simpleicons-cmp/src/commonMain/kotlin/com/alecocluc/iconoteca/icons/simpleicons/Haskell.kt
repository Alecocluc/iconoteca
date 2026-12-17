package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Haskell: ImageVector
    get() {
        if (_Haskell != null) {
            return _Haskell!!
        }
        _Haskell = ImageVector.Builder(
            name = "Haskell",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 3.535f)
                lineTo(5.647f, 12f)
                lineTo(0f, 20.465f)
                horizontalLineToRelative(4.235f)
                lineTo(9.883f, 12f)
                lineTo(4.235f, 3.535f)
                close()
                moveToRelative(5.647f, 0f)
                lineTo(11.294f, 12f)
                lineToRelative(-5.647f, 8.465f)
                horizontalLineToRelative(4.235f)
                lineToRelative(3.53f, -5.29f)
                lineToRelative(3.53f, 5.29f)
                horizontalLineToRelative(4.234f)
                lineTo(9.883f, 3.535f)
                close()
                moveToRelative(8.941f, 4.938f)
                lineToRelative(1.883f, 2.822f)
                horizontalLineTo(24f)
                verticalLineTo(8.473f)
                close()
                moveToRelative(2.824f, 4.232f)
                lineToRelative(1.882f, 2.822f)
                horizontalLineTo(24f)
                verticalLineToRelative(-2.822f)
                close()
            }
        }.build()
        return _Haskell!!
    }

@Suppress("ObjectPropertyName")
private var _Haskell: ImageVector? = null
