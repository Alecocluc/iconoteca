package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FaceLaugh: ImageVector
    get() {
        if (_FaceLaugh != null) {
            return _FaceLaugh!!
        }
        _FaceLaugh = ImageVector.Builder(
            name = "FaceLaugh",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                close()
                moveTo(101.6f, 314f)
                curveToRelative(-3.7f, -13.7f, 7.5f, -26f, 21.7f, -26f)
                lineToRelative(265.4f, 0f)
                curveToRelative(14.2f, 0f, 25.4f, 12.3f, 21.7f, 26f)
                curveToRelative(-18.5f, 68f, -80.6f, 118f, -154.4f, 118f)
                reflectiveCurveTo(120f, 382f, 101.6f, 314f)
                close()
                moveTo(144f, 192f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
                moveToRelative(192f, -32f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
            }
        }.build()
        return _FaceLaugh!!
    }

@Suppress("ObjectPropertyName")
private var _FaceLaugh: ImageVector? = null
