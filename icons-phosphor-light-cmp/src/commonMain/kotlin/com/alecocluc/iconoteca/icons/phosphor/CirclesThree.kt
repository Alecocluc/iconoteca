package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CirclesThree: ImageVector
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
                moveTo(170f, 76f)
                arcToRelative(42f, 42f, 0f, true, false, -42f, 42f)
                arcTo(42f, 42f, 0f, false, false, 170f, 76f)
                close()
                moveToRelative(-42f, 30f)
                arcToRelative(30f, 30f, 0f, true, true, 30f, -30f)
                arcTo(30f, 30f, 0f, false, true, 128f, 106f)
                close()
                moveToRelative(60f, 24f)
                arcToRelative(42f, 42f, 0f, true, false, 42f, 42f)
                arcTo(42f, 42f, 0f, false, false, 188f, 130f)
                close()
                moveToRelative(0f, 72f)
                arcToRelative(30f, 30f, 0f, true, true, 30f, -30f)
                arcTo(30f, 30f, 0f, false, true, 188f, 202f)
                close()
                moveTo(68f, 130f)
                arcToRelative(42f, 42f, 0f, true, false, 42f, 42f)
                arcTo(42f, 42f, 0f, false, false, 68f, 130f)
                close()
                moveToRelative(0f, 72f)
                arcToRelative(30f, 30f, 0f, true, true, 30f, -30f)
                arcTo(30f, 30f, 0f, false, true, 68f, 202f)
                close()
            }
        }.build()
        return _CirclesThree!!
    }

@Suppress("ObjectPropertyName")
private var _CirclesThree: ImageVector? = null
