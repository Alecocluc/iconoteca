package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Baby: ImageVector
    get() {
        if (_Baby != null) {
            return _Baby!!
        }
        _Baby = ImageVector.Builder(
            name = "Baby",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92f, 140f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 92f, 140f)
                close()
                moveToRelative(72f, -24f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 164f, 116f)
                close()
                moveToRelative(-12.27f, 45.23f)
                arcToRelative(45f, 45f, 0f, false, true, -47.46f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -8.54f, 13.54f)
                arcToRelative(61f, 61f, 0f, false, false, 64.54f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -8.54f, -13.54f)
                close()
                moveTo(232f, 128f)
                arcTo(104f, 104f, 0f, true, true, 128f, 24f)
                arcTo(104.11f, 104.11f, 0f, false, true, 232f, 128f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(88.11f, 88.11f, 0f, false, false, -84.09f, -87.91f)
                curveTo(120.32f, 56.38f, 120f, 71.88f, 120f, 72f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                arcToRelative(24f, 24f, 0f, false, true, -48f, 0f)
                curveToRelative(0f, -0.73f, 0.13f, -14.3f, 8.46f, -30.63f)
                arcTo(88f, 88f, 0f, true, false, 216f, 128f)
                close()
            }
        }.build()
        return _Baby!!
    }

@Suppress("ObjectPropertyName")
private var _Baby: ImageVector? = null
