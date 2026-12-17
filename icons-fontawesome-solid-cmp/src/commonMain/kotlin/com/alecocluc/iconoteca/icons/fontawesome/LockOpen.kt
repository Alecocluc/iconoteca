package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LockOpen: ImageVector
    get() {
        if (_LockOpen != null) {
            return _LockOpen!!
        }
        _LockOpen = ImageVector.Builder(
            name = "LockOpen",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 96f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                reflectiveCurveToRelative(64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -70.7f, -57.3f, -128f, -128f, -128f)
                reflectiveCurveTo(320f, 25.3f, 320f, 96f)
                lineToRelative(0f, 64f)
                lineToRelative(-160f, 0f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(256f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -224f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -64f)
                close()
            }
        }.build()
        return _LockOpen!!
    }

@Suppress("ObjectPropertyName")
private var _LockOpen: ImageVector? = null
