package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.Send: ImageVector
    get() {
        if (_Send != null) {
            return _Send!!
        }
        _Send = ImageVector.Builder(
            name = "Send",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.864f, 3.549f)
                lineToRelative(-6.454f, 17.868f)
                arcToRelative(1.55f, 1.55f, 0f, false, true, -1.41f, 0.903f)
                arcToRelative(1.54f, 1.54f, 0f, false, true, -1.394f, -0.874f)
                lineToRelative(-2.88f, -5.759f)
                close()
                moveToRelative(-1.414f, -1.414f)
                lineToRelative(-12.139f, 12.138f)
                lineToRelative(-5.728f, -2.864f)
                arcToRelative(1.55f, 1.55f, 0f, false, true, -0.903f, -1.409f)
                curveToRelative(0f, -0.606f, 0.353f, -1.157f, 0.981f, -1.44f)
                close()
            }
        }.build()
        return _Send!!
    }

@Suppress("ObjectPropertyName")
private var _Send: ImageVector? = null
