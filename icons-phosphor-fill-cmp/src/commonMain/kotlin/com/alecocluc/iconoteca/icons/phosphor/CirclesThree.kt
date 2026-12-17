package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CirclesThree: ImageVector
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
                moveTo(128f, 120f)
                arcToRelative(44f, 44f, 0f, true, true, 44f, -44f)
                arcTo(44.05f, 44.05f, 0f, false, true, 128f, 120f)
                close()
                moveToRelative(60f, 8f)
                arcToRelative(44f, 44f, 0f, true, false, 44f, 44f)
                arcTo(44.05f, 44.05f, 0f, false, false, 188f, 128f)
                close()
                moveTo(68f, 128f)
                arcToRelative(44f, 44f, 0f, true, false, 44f, 44f)
                arcTo(44.05f, 44.05f, 0f, false, false, 68f, 128f)
                close()
            }
        }.build()
        return _CirclesThree!!
    }

@Suppress("ObjectPropertyName")
private var _CirclesThree: ImageVector? = null
