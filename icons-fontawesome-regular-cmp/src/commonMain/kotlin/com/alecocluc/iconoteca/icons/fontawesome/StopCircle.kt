package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.StopCircle: ImageVector
    get() {
        if (_StopCircle != null) {
            return _StopCircle!!
        }
        _StopCircle = ImageVector.Builder(
            name = "StopCircle",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 48f)
                arcToRelative(208f, 208f, 0f, true, true, 0f, 416f)
                arcToRelative(208f, 208f, 0f, true, true, 0f, -416f)
                close()
                moveToRelative(0f, 464f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                close()
                moveTo(160f, 192f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(128f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -128f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-128f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                close()
                moveToRelative(48f, 112f)
                lineToRelative(0f, -96f)
                lineToRelative(96f, 0f)
                lineToRelative(0f, 96f)
                lineToRelative(-96f, 0f)
                close()
            }
        }.build()
        return _StopCircle!!
    }

@Suppress("ObjectPropertyName")
private var _StopCircle: ImageVector? = null
