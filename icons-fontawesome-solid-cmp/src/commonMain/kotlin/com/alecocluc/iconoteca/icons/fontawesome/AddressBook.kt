package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.AddressBook: ImageVector
    get() {
        if (_AddressBook != null) {
            return _AddressBook!!
        }
        _AddressBook = ImageVector.Builder(
            name = "AddressBook",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 0f)
                curveTo(60.7f, 0f, 32f, 28.7f, 32f, 64f)
                lineToRelative(0f, 384f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(288f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -384f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(96f, 0f)
                close()
                moveTo(208f, 288f)
                lineToRelative(64f, 0f)
                curveToRelative(44.2f, 0f, 80f, 35.8f, 80f, 80f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineToRelative(-192f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                curveToRelative(0f, -44.2f, 35.8f, -80f, 80f, -80f)
                close()
                moveToRelative(-24f, -96f)
                arcToRelative(56f, 56f, 0f, true, true, 112f, 0f)
                arcToRelative(56f, 56f, 0f, true, true, -112f, 0f)
                close()
                moveTo(512f, 80f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                reflectiveCurveToRelative(-16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                reflectiveCurveToRelative(16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -64f)
                close()
                moveToRelative(0f, 128f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                reflectiveCurveToRelative(-16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                reflectiveCurveToRelative(16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -64f)
                close()
                moveTo(496f, 320f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                reflectiveCurveToRelative(16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                close()
            }
        }.build()
        return _AddressBook!!
    }

@Suppress("ObjectPropertyName")
private var _AddressBook: ImageVector? = null
