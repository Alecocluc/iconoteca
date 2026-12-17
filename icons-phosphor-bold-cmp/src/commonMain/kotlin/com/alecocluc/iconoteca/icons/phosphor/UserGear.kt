package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.UserGear: ImageVector
    get() {
        if (_UserGear != null) {
            return _UserGear!!
        }
        _UserGear = ImageVector.Builder(
            name = "UserGear",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152.5f, 156.53f)
                arcToRelative(72f, 72f, 0f, true, false, -89f, 0f)
                arcToRelative(124f, 124f, 0f, false, false, -48.69f, 35.75f)
                arcToRelative(12f, 12f, 0f, false, false, 18.38f, 15.44f)
                curveTo(52.54f, 184.69f, 79.11f, 172f, 108f, 172f)
                curveToRelative(37f, 0f, 61.12f, 19.42f, 74.81f, 35.72f)
                arcToRelative(12f, 12f, 0f, true, false, 18.38f, -15.44f)
                arcTo(124f, 124f, 0f, false, false, 152.5f, 156.53f)
                close()
                moveTo(60f, 100f)
                arcToRelative(48f, 48f, 0f, true, true, 48f, 48f)
                arcTo(48.05f, 48.05f, 0f, false, true, 60f, 100f)
                close()
                moveToRelative(182.73f, 41.23f)
                lineToRelative(-3.31f, 1.08f)
                lineToRelative(2f, 2.82f)
                arcToRelative(12f, 12f, 0f, true, true, -19.41f, 14.1f)
                lineTo(220f, 156.41f)
                lineTo(218f, 159.23f)
                arcToRelative(12f, 12f, 0f, true, true, -19.41f, -14.1f)
                lineToRelative(2f, -2.82f)
                lineToRelative(-3.31f, -1.08f)
                arcToRelative(12f, 12f, 0f, false, true, 7.42f, -22.82f)
                lineToRelative(3.31f, 1.07f)
                verticalLineTo(116f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(3.48f)
                lineToRelative(3.31f, -1.07f)
                arcToRelative(12f, 12f, 0f, false, true, 7.42f, 22.82f)
                close()
            }
        }.build()
        return _UserGear!!
    }

@Suppress("ObjectPropertyName")
private var _UserGear: ImageVector? = null
