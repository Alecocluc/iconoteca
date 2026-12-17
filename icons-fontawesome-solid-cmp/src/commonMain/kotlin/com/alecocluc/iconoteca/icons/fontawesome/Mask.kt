package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Mask: ImageVector
    get() {
        if (_Mask != null) {
            return _Mask!!
        }
        _Mask = ImageVector.Builder(
            name = "Mask",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, 64f)
                curveTo(64f, 64f, 0f, 160f, 0f, 272f)
                reflectiveCurveTo(80f, 448f, 176f, 448f)
                lineToRelative(8.4f, 0f)
                curveToRelative(24.2f, 0f, 46.4f, -13.7f, 57.2f, -35.4f)
                lineToRelative(23.2f, -46.3f)
                curveToRelative(4.4f, -8.8f, 13.3f, -14.3f, 23.2f, -14.3f)
                reflectiveCurveToRelative(18.8f, 5.5f, 23.2f, 14.3f)
                lineToRelative(23.2f, 46.3f)
                curveToRelative(10.8f, 21.7f, 33f, 35.4f, 57.2f, 35.4f)
                lineToRelative(8.4f, 0f)
                curveToRelative(96f, 0f, 176f, -64f, 176f, -176f)
                reflectiveCurveTo(512f, 64f, 288f, 64f)
                close()
                moveTo(96f, 256f)
                arcToRelative(64f, 64f, 0f, true, true, 128f, 0f)
                arcToRelative(64f, 64f, 0f, true, true, -128f, 0f)
                close()
                moveToRelative(320f, -64f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, 128f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, -128f)
                close()
            }
        }.build()
        return _Mask!!
    }

@Suppress("ObjectPropertyName")
private var _Mask: ImageVector? = null
