package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Burpsuite: ImageVector
    get() {
        if (_Burpsuite != null) {
            return _Burpsuite!!
        }
        _Burpsuite = ImageVector.Builder(
            name = "Burpsuite",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                close()
                moveToRelative(11.063f, 3.357f)
                horizontalLineToRelative(1.874f)
                verticalLineToRelative(2.756f)
                lineTo(10.41f, 9.2f)
                horizontalLineToRelative(2.527f)
                verticalLineToRelative(3.748f)
                horizontalLineToRelative(4.579f)
                lineToRelative(-4.578f, 5.592f)
                verticalLineToRelative(2.104f)
                horizontalLineToRelative(-1.876f)
                verticalLineToRelative(-2.758f)
                lineToRelative(2.528f, -3.086f)
                horizontalLineToRelative(-2.527f)
                verticalLineTo(11.05f)
                horizontalLineToRelative(-4.58f)
                lineToRelative(4.58f, -5.592f)
                close()
            }
        }.build()
        return _Burpsuite!!
    }

@Suppress("ObjectPropertyName")
private var _Burpsuite: ImageVector? = null
