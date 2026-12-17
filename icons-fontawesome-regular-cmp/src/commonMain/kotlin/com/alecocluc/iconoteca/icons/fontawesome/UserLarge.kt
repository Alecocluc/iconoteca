package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.UserLarge: ImageVector
    get() {
        if (_UserLarge != null) {
            return _UserLarge!!
        }
        _UserLarge = ImageVector.Builder(
            name = "UserLarge",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 128f)
                arcToRelative(80f, 80f, 0f, true, true, 160f, 0f)
                arcToRelative(80f, 80f, 0f, true, true, -160f, 0f)
                close()
                moveToRelative(208f, 0f)
                arcToRelative(128f, 128f, 0f, true, false, -256f, 0f)
                arcToRelative(128f, 128f, 0f, true, false, 256f, 0f)
                close()
                moveTo(48f, 480f)
                curveToRelative(0f, -70.7f, 57.3f, -128f, 128f, -128f)
                lineToRelative(96f, 0f)
                curveToRelative(70.7f, 0f, 128f, 57.3f, 128f, 128f)
                lineToRelative(0f, 8f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -8f)
                curveToRelative(0f, -97.2f, -78.8f, -176f, -176f, -176f)
                lineToRelative(-96f, 0f)
                curveTo(78.8f, 304f, 0f, 382.8f, 0f, 480f)
                lineToRelative(0f, 8f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -8f)
                close()
            }
        }.build()
        return _UserLarge!!
    }

@Suppress("ObjectPropertyName")
private var _UserLarge: ImageVector? = null
