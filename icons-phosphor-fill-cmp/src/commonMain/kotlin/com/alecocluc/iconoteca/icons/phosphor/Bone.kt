package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Bone: ImageVector
    get() {
        if (_Bone != null) {
            return _Bone!!
        }
        _Bone = ImageVector.Builder(
            name = "Bone",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(231.12f, 107.72f)
                arcToRelative(35.91f, 35.91f, 0f, false, true, -46.19f, 6.8f)
                arcToRelative(0.14f, 0.14f, 0f, false, false, -0.1f, 0f)
                lineToRelative(-70.35f, 70.36f)
                reflectiveCurveToRelative(0f, 0f, 0f, 0.08f)
                arcToRelative(36f, 36f, 0f, true, true, -66.37f, 22.92f)
                arcToRelative(36f, 36f, 0f, true, true, 22.92f, -66.37f)
                arcToRelative(0.14f, 0.14f, 0f, false, false, 0.1f, 0f)
                lineToRelative(70.35f, -70.36f)
                reflectiveCurveToRelative(0f, 0f, 0f, -0.08f)
                arcToRelative(36f, 36f, 0f, true, true, 66.37f, -22.92f)
                arcToRelative(36f, 36f, 0f, false, true, 23.27f, 59.57f)
                close()
            }
        }.build()
        return _Bone!!
    }

@Suppress("ObjectPropertyName")
private var _Bone: ImageVector? = null
