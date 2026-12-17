package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Voicemail: ImageVector
    get() {
        if (_Voicemail != null) {
            return _Voicemail!!
        }
        _Voicemail = ImageVector.Builder(
            name = "Voicemail",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 160f)
                arcToRelative(80f, 80f, 0f, true, true, 0f, 160f)
                arcToRelative(80f, 80f, 0f, true, true, 0f, -160f)
                close()
                moveTo(263.8f, 320f)
                curveToRelative(15.3f, -22.9f, 24.2f, -50.4f, 24.2f, -80f)
                curveToRelative(0f, -79.5f, -64.5f, -144f, -144f, -144f)
                reflectiveCurveTo(0f, 160.5f, 0f, 240f)
                reflectiveCurveTo(64.5f, 384f, 144f, 384f)
                lineToRelative(352f, 0f)
                curveToRelative(79.5f, 0f, 144f, -64.5f, 144f, -144f)
                reflectiveCurveTo(575.5f, 96f, 496f, 96f)
                reflectiveCurveTo(352f, 160.5f, 352f, 240f)
                curveToRelative(0f, 29.6f, 8.9f, 57.1f, 24.2f, 80f)
                lineToRelative(-112.5f, 0f)
                close()
                moveTo(496f, 160f)
                arcToRelative(80f, 80f, 0f, true, true, 0f, 160f)
                arcToRelative(80f, 80f, 0f, true, true, 0f, -160f)
                close()
            }
        }.build()
        return _Voicemail!!
    }

@Suppress("ObjectPropertyName")
private var _Voicemail: ImageVector? = null
