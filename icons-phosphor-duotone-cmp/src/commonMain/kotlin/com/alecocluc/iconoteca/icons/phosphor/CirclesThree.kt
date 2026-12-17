package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CirclesThree: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 112f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 128f, 112f)
                close()
                moveToRelative(60f, 24f)
                arcToRelative(36f, 36f, 0f, true, false, 36f, 36f)
                arcTo(36f, 36f, 0f, false, false, 188f, 136f)
                close()
                moveTo(68f, 136f)
                arcToRelative(36f, 36f, 0f, true, false, 36f, 36f)
                arcTo(36f, 36f, 0f, false, false, 68f, 136f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172f, 76f)
                arcToRelative(44f, 44f, 0f, true, false, -44f, 44f)
                arcTo(44.05f, 44.05f, 0f, false, false, 172f, 76f)
                close()
                moveToRelative(-44f, 28f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 128f, 104f)
                close()
                moveToRelative(60f, 24f)
                arcToRelative(44f, 44f, 0f, true, false, 44f, 44f)
                arcTo(44.05f, 44.05f, 0f, false, false, 188f, 128f)
                close()
                moveToRelative(0f, 72f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 188f, 200f)
                close()
                moveTo(68f, 128f)
                arcToRelative(44f, 44f, 0f, true, false, 44f, 44f)
                arcTo(44.05f, 44.05f, 0f, false, false, 68f, 128f)
                close()
                moveToRelative(0f, 72f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 68f, 200f)
                close()
            }
        }.build()
        return _CirclesThree!!
    }

@Suppress("ObjectPropertyName")
private var _CirclesThree: ImageVector? = null
