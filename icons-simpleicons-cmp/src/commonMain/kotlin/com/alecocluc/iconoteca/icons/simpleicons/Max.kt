package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Max: ImageVector
    get() {
        if (_Max != null) {
            return _Max!!
        }
        _Max = ImageVector.Builder(
            name = "Max",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.769f, 0f)
                arcTo(1.77f, 1.77f, 0f, false, false, 0f, 1.769f)
                verticalLineTo(22.23f)
                arcTo(1.77f, 1.77f, 0f, false, false, 1.769f, 24f)
                horizontalLineTo(22.23f)
                arcTo(1.77f, 1.77f, 0f, false, false, 24f, 22.231f)
                verticalLineTo(1.77f)
                arcTo(1.77f, 1.77f, 0f, false, false, 22.231f, 0f)
                close()
                moveToRelative(12.485f, 3.28f)
                arcToRelative(4.301f, 4.301f, 0f, false, true, 4.3f, 4.302f)
                arcToRelative(4.301f, 4.301f, 0f, false, true, -1.993f, 3.63f)
                arcToRelative(6.085f, 6.085f, 0f, false, true, 1.054f, 3.422f)
                arcToRelative(6.085f, 6.085f, 0f, false, true, -6.085f, 6.085f)
                arcToRelative(6.085f, 6.085f, 0f, false, true, -6.085f, -6.085f)
                arcToRelative(6.085f, 6.085f, 0f, false, true, 4.66f, -5.916f)
                arcToRelative(4.301f, 4.301f, 0f, false, true, -0.152f, -1.136f)
                arcToRelative(4.301f, 4.301f, 0f, false, true, 4.301f, -4.301f)
                close()
                moveToRelative(0f, 1.849f)
                arcToRelative(2.453f, 2.453f, 0f, false, false, -2.453f, 2.453f)
                arcToRelative(2.453f, 2.453f, 0f, false, false, 2.453f, 2.453f)
                arcToRelative(2.453f, 2.453f, 0f, false, false, 2.453f, -2.453f)
                arcToRelative(2.453f, 2.453f, 0f, false, false, -2.453f, -2.453f)
                close()
                moveToRelative(-2.724f, 5.268f)
                arcToRelative(4.237f, 4.237f, 0f, false, false, -4.237f, 4.237f)
                arcToRelative(4.237f, 4.237f, 0f, false, false, 4.237f, 4.237f)
                arcToRelative(4.237f, 4.237f, 0f, false, false, 4.237f, -4.237f)
                arcToRelative(4.237f, 4.237f, 0f, false, false, -4.237f, -4.237f)
                close()
                moveToRelative(0.032f, 2.54f)
                arcToRelative(1.781f, 1.781f, 0f, true, true, 0f, 3.562f)
                arcToRelative(1.781f, 1.781f, 0f, false, true, 0f, -3.562f)
                close()
            }
        }.build()
        return _Max!!
    }

@Suppress("ObjectPropertyName")
private var _Max: ImageVector? = null
