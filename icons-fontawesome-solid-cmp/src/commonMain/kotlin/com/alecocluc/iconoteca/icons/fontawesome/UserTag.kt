package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UserTag: ImageVector
    get() {
        if (_UserTag != null) {
            return _UserTag!!
        }
        _UserTag = ImageVector.Builder(
            name = "UserTag",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256.1f, 8f)
                arcToRelative(120f, 120f, 0f, true, true, 0f, 240f)
                arcToRelative(120f, 120f, 0f, true, true, 0f, -240f)
                close()
                moveTo(226.4f, 304f)
                lineToRelative(59.4f, 0f)
                curveToRelative(6.7f, 0f, 13.2f, 0.4f, 19.7f, 1.1f)
                curveToRelative(-0.9f, 4.9f, -1.4f, 9.9f, -1.4f, 15f)
                lineToRelative(0f, 92.1f)
                curveToRelative(0f, 25.5f, 10.1f, 49.9f, 28.1f, 67.9f)
                lineToRelative(31.9f, 31.9f)
                lineToRelative(-286.3f, 0f)
                curveToRelative(-16.4f, 0f, -29.7f, -13.3f, -29.7f, -29.7f)
                curveToRelative(0f, -98.5f, 79.8f, -178.3f, 178.3f, -178.3f)
                close()
                moveTo(352.1f, 412.2f)
                lineToRelative(0f, -92.1f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(92.1f, 0f)
                curveToRelative(12.7f, 0f, 24.9f, 5.1f, 33.9f, 14.1f)
                lineToRelative(96f, 96f)
                curveToRelative(18.7f, 18.7f, 18.7f, 49.1f, 0f, 67.9f)
                lineToRelative(-76.1f, 76.1f)
                curveToRelative(-18.7f, 18.7f, -49.1f, 18.7f, -67.9f, 0f)
                lineToRelative(-96f, -96f)
                curveToRelative(-9f, -9f, -14.1f, -21.2f, -14.1f, -33.9f)
                close()
                moveToRelative(104f, -44.2f)
                arcToRelative(24f, 24f, 0f, true, false, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, 48f, 0f)
                close()
            }
        }.build()
        return _UserTag!!
    }

@Suppress("ObjectPropertyName")
private var _UserTag: ImageVector? = null
