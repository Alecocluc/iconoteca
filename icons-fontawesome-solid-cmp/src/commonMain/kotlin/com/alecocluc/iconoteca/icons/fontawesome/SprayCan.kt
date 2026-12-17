package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SprayCan: ImageVector
    get() {
        if (_SprayCan != null) {
            return _SprayCan!!
        }
        _SprayCan = ImageVector.Builder(
            name = "SprayCan",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 0f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 80f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
                moveTo(64f, 256f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                lineToRelative(128f, 0f)
                curveToRelative(53f, 0f, 96f, 43f, 96f, 96f)
                lineToRelative(0f, 208f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-224f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -208f)
                close()
                moveToRelative(240f, 80f)
                arcToRelative(80f, 80f, 0f, true, false, -160f, 0f)
                arcToRelative(80f, 80f, 0f, true, false, 160f, 0f)
                close()
                moveTo(320f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
                moveTo(448f, 32f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
                moveToRelative(64f, 32f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
                moveToRelative(32f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
                moveTo(512f, 256f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
                moveTo(448f, 128f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
            }
        }.build()
        return _SprayCan!!
    }

@Suppress("ObjectPropertyName")
private var _SprayCan: ImageVector? = null
