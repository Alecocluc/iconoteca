package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PersonSimpleWalk: ImageVector
    get() {
        if (_PersonSimpleWalk != null) {
            return _PersonSimpleWalk!!
        }
        _PersonSimpleWalk = ImageVector.Builder(
            name = "PersonSimpleWalk",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 48f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, 32f)
                arcTo(32f, 32f, 0f, false, true, 120f, 48f)
                close()
                moveToRelative(88f, 88f)
                curveToRelative(-28.64f, 0f, -41.81f, -13.3f, -55.75f, -27.37f)
                curveToRelative(-3.53f, -3.57f, -7.18f, -7.26f, -11f, -10.58f)
                curveToRelative(-37f, -32.14f, -96.22f, 22.73f, -98.72f, 25.08f)
                arcToRelative(8f, 8f, 0f, false, false, 10.95f, 11.66f)
                arcTo(163.88f, 163.88f, 0f, false, true, 84f, 113f)
                curveToRelative(13.78f, -7.38f, 25.39f, -10.23f, 34.7f, -8.58f)
                lineTo(64.66f, 228.81f)
                arcToRelative(8f, 8f, 0f, false, false, 4.15f, 10.52f)
                arcTo(7.84f, 7.84f, 0f, false, false, 72f, 240f)
                arcToRelative(8f, 8f, 0f, false, false, 7.34f, -4.81f)
                lineToRelative(33.59f, -77.27f)
                lineTo(144f, 180.12f)
                verticalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, false, -3.35f, -6.51f)
                lineToRelative(-37.2f, -26.57f)
                lineTo(132.88f, 112f)
                curveToRelative(2.64f, 2.44f, 5.26f, 5.07f, 8f, 7.84f)
                curveTo(155.05f, 134.19f, 172.69f, 152f, 208f, 152f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _PersonSimpleWalk!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSimpleWalk: ImageVector? = null
