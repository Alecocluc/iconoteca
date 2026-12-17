package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CirclesThree: ImageVector
    get() {
        if (_CirclesThree != null) {
            return _CirclesThree!!
        }
        _CirclesThree = ImageVector.Builder(
            name = "CirclesThree",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 76f)
                arcToRelative(40f, 40f, 0f, true, false, -40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 168f, 76f)
                close()
                moveToRelative(-40f, 32f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 128f, 108f)
                close()
                moveToRelative(60f, 24f)
                arcToRelative(40f, 40f, 0f, true, false, 40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 188f, 132f)
                close()
                moveToRelative(0f, 72f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 188f, 204f)
                close()
                moveTo(68f, 132f)
                arcToRelative(40f, 40f, 0f, true, false, 40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 68f, 132f)
                close()
                moveToRelative(0f, 72f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 68f, 204f)
                close()
            }
        }.build()
        return _CirclesThree!!
    }

@Suppress("ObjectPropertyName")
private var _CirclesThree: ImageVector? = null
