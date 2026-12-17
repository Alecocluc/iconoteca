package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Dove: ImageVector
    get() {
        if (_Dove != null) {
            return _Dove!!
        }
        _Dove = ImageVector.Builder(
            name = "Dove",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(496f, 64f)
                curveToRelative(13.2f, 0f, 20.7f, 15.1f, 12.8f, 25.6f)
                lineTo(480f, 128f)
                lineTo(480f, 304f)
                curveToRelative(0f, 79.5f, -64.5f, 144f, -144f, 144f)
                lineToRelative(-112f, 0f)
                lineToRelative(-46.3f, 46.3f)
                curveToRelative(-10.4f, 10.4f, -26.5f, 12.4f, -39.1f, 4.8f)
                lineTo(41.5f, 440.9f)
                curveToRelative(-17f, -10.2f, -15f, -35.5f, 3.4f, -42.9f)
                lineTo(160f, 352f)
                curveTo(23.8f, 311.1f, 7.5f, 169.8f, 22f, 95.7f)
                curveTo(25.6f, 77.9f, 45.3f, 71.4f, 61.3f, 80.2f)
                lineTo(320f, 224f)
                lineTo(320f, 144f)
                curveToRelative(0f, -44.2f, 35.8f, -80f, 80f, -80f)
                lineToRelative(96f, 0f)
                close()
                moveToRelative(-96f, 56f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                close()
                moveTo(182.5f, -9.6f)
                curveToRelative(12.4f, -13.7f, 33.3f, -8.9f, 42.5f, 7.1f)
                lineToRelative(56.4f, 98.3f)
                curveToRelative(-5.8f, 14.4f, -9.2f, 30.1f, -9.4f, 46.5f)
                lineTo(138.1f, 68f)
                curveToRelative(10.1f, -31.6f, 27f, -58.4f, 44.4f, -77.6f)
                close()
            }
        }.build()
        return _Dove!!
    }

@Suppress("ObjectPropertyName")
private var _Dove: ImageVector? = null
