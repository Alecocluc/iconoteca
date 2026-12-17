package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Synagogue: ImageVector
    get() {
        if (_Synagogue != null) {
            return _Synagogue!!
        }
        _Synagogue = ImageVector.Builder(
            name = "Synagogue",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 80f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                reflectiveCurveToRelative(64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 32f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, -32f)
                close()
                moveToRelative(0f, 368f)
                lineToRelative(0f, -288f)
                lineToRelative(128f, 0f)
                lineToRelative(126.2f, -84.2f)
                curveToRelative(10.7f, -7.2f, 24.8f, -7.2f, 35.5f, 0f)
                lineToRelative(126.2f, 84.2f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, 288f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(80f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                close()
                moveTo(560f, 112f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                reflectiveCurveToRelative(64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 32f)
                close()
                moveTo(224f, 384f)
                lineToRelative(0f, 80f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                reflectiveCurveToRelative(-64f, 28.7f, -64f, 64f)
                close()
                moveToRelative(64f, -152f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, -80f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, 80f)
                close()
            }
        }.build()
        return _Synagogue!!
    }

@Suppress("ObjectPropertyName")
private var _Synagogue: ImageVector? = null
