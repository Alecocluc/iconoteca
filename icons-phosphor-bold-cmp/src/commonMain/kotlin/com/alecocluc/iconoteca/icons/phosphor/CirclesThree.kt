package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CirclesThree: ImageVector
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
                moveTo(176f, 76f)
                arcToRelative(48f, 48f, 0f, true, false, -48f, 48f)
                arcTo(48.05f, 48.05f, 0f, false, false, 176f, 76f)
                close()
                moveToRelative(-48f, 24f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 128f, 100f)
                close()
                moveToRelative(60f, 24f)
                arcToRelative(48f, 48f, 0f, true, false, 48f, 48f)
                arcTo(48.05f, 48.05f, 0f, false, false, 188f, 124f)
                close()
                moveToRelative(0f, 72f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 188f, 196f)
                close()
                moveTo(68f, 124f)
                arcToRelative(48f, 48f, 0f, true, false, 48f, 48f)
                arcTo(48.05f, 48.05f, 0f, false, false, 68f, 124f)
                close()
                moveToRelative(0f, 72f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 68f, 196f)
                close()
            }
        }.build()
        return _CirclesThree!!
    }

@Suppress("ObjectPropertyName")
private var _CirclesThree: ImageVector? = null
