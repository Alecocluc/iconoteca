package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Testcafe: ImageVector
    get() {
        if (_Testcafe != null) {
            return _Testcafe!!
        }
        _Testcafe = ImageVector.Builder(
            name = "Testcafe",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20.315f, 4.319f)
                lineToRelative(-8.69f, 8.719f)
                lineToRelative(-3.31f, -3.322f)
                lineToRelative(-2.069f, 2.076f)
                lineToRelative(5.379f, 5.398f)
                lineToRelative(10.76f, -10.796f)
                close()
                moveTo(5.849f, 14.689f)
                lineTo(0f, 19.682f)
                horizontalLineToRelative(24f)
                lineToRelative(-5.864f, -4.991f)
                horizontalLineToRelative(-3.2f)
                lineToRelative(-1.024f, 0.896f)
                horizontalLineToRelative(3.584f)
                lineToRelative(3.072f, 2.815f)
                horizontalLineTo(3.417f)
                lineToRelative(3.072f, -2.815f)
                horizontalLineToRelative(2.688f)
                lineToRelative(-0.896f, -0.896f)
                close()
            }
        }.build()
        return _Testcafe!!
    }

@Suppress("ObjectPropertyName")
private var _Testcafe: ImageVector? = null
