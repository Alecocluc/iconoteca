package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CloudLightning: ImageVector
    get() {
        if (_CloudLightning != null) {
            return _CloudLightning!!
        }
        _CloudLightning = ImageVector.Builder(
            name = "CloudLightning",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(156f, 12f)
                arcTo(80.22f, 80.22f, 0f, false, false, 82.39f, 60.36f)
                arcTo(56.76f, 56.76f, 0f, false, false, 76f, 60f)
                arcToRelative(56f, 56f, 0f, false, false, 0f, 112f)
                horizontalLineToRelative(30.81f)
                lineToRelative(-13.1f, 21.82f)
                arcTo(12f, 12f, 0f, false, false, 104f, 212f)
                horizontalLineToRelative(18.81f)
                lineToRelative(-13.1f, 21.82f)
                arcToRelative(12f, 12f, 0f, true, false, 20.58f, 12.35f)
                lineToRelative(24f, -40f)
                arcTo(12f, 12f, 0f, false, false, 144f, 188f)
                horizontalLineTo(125.19f)
                lineToRelative(9.6f, -16f)
                horizontalLineTo(156f)
                arcToRelative(80f, 80f, 0f, false, false, 0f, -160f)
                close()
                moveToRelative(0f, 136f)
                horizontalLineTo(76f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, -64f)
                horizontalLineToRelative(0.28f)
                curveToRelative(-0.11f, 1.1f, -0.2f, 2.2f, -0.26f, 3.3f)
                arcToRelative(12f, 12f, 0f, true, false, 24f, 1.39f)
                arcTo(56.06f, 56.06f, 0f, true, true, 156f, 148f)
                close()
            }
        }.build()
        return _CloudLightning!!
    }

@Suppress("ObjectPropertyName")
private var _CloudLightning: ImageVector? = null
