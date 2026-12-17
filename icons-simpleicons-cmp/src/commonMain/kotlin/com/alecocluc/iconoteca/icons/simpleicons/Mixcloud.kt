package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Mixcloud: ImageVector
    get() {
        if (_Mixcloud != null) {
            return _Mixcloud!!
        }
        _Mixcloud = ImageVector.Builder(
            name = "Mixcloud",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.462f, 8.596f)
                lineToRelative(1.372f, 6.49f)
                horizontalLineToRelative(0.319f)
                lineToRelative(1.372f, -6.49f)
                horizontalLineToRelative(2.462f)
                verticalLineToRelative(6.808f)
                horizontalLineTo(6.742f)
                verticalLineToRelative(-5.68f)
                lineToRelative(0.232f, -0.81f)
                horizontalLineToRelative(-0.402f)
                lineToRelative(-1.43f, 6.49f)
                horizontalLineTo(2.854f)
                lineToRelative(-1.44f, -6.49f)
                horizontalLineToRelative(-0.391f)
                lineToRelative(0.222f, 0.81f)
                verticalLineToRelative(5.68f)
                horizontalLineTo(0f)
                verticalLineTo(8.596f)
                close()
                moveTo(24f, 8.63f)
                verticalLineToRelative(1.429f)
                lineTo(21.257f, 12f)
                lineTo(24f, 13.941f)
                verticalLineToRelative(1.43f)
                lineToRelative(-3.235f, -2.329f)
                horizontalLineToRelative(-0.348f)
                lineToRelative(-3.226f, 2.329f)
                verticalLineToRelative(-1.43f)
                lineToRelative(2.734f, -1.94f)
                lineToRelative(-2.733f, -1.942f)
                verticalLineTo(8.63f)
                lineToRelative(3.225f, 2.338f)
                horizontalLineToRelative(0.348f)
                close()
                moveToRelative(-7.869f, 2.75f)
                verticalLineToRelative(1.24f)
                horizontalLineTo(9.304f)
                verticalLineToRelative(-1.24f)
                close()
            }
        }.build()
        return _Mixcloud!!
    }

@Suppress("ObjectPropertyName")
private var _Mixcloud: ImageVector? = null
