package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Intersect: ImageVector
    get() {
        if (_Intersect != null) {
            return _Intersect!!
        }
        _Intersect = ImageVector.Builder(
            name = "Intersect",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172.91f, 83.09f)
                arcToRelative(78f, 78f, 0f, true, false, -89.82f, 89.82f)
                arcToRelative(78f, 78f, 0f, true, false, 89.82f, -89.82f)
                close()
                moveTo(30f, 96f)
                arcTo(66f, 66f, 0f, false, true, 160.49f, 82f)
                horizontalLineTo(160f)
                arcToRelative(78.09f, 78.09f, 0f, false, false, -78f, 78f)
                curveToRelative(0f, 0.17f, 0f, 0.33f, 0f, 0.49f)
                arcTo(66.1f, 66.1f, 0f, false, true, 30f, 96f)
                close()
                moveToRelative(64f, 64f)
                arcToRelative(65.62f, 65.62f, 0f, false, true, 6f, -27.49f)
                lineTo(123.49f, 156f)
                arcTo(65.62f, 65.62f, 0f, false, true, 96f, 162f)
                curveToRelative(-0.65f, 0f, -1.3f, 0f, -2f, -0.05f)
                curveTo(94f, 161.3f, 94f, 160.65f, 94f, 160f)
                close()
                moveToRelative(40.23f, -10.25f)
                lineToRelative(-28f, -28f)
                arcToRelative(66.47f, 66.47f, 0f, false, true, 15.52f, -15.52f)
                lineToRelative(28f, 28f)
                arcTo(66.47f, 66.47f, 0f, false, true, 134.23f, 149.75f)
                close()
                moveTo(162f, 96f)
                arcToRelative(65.62f, 65.62f, 0f, false, true, -6f, 27.49f)
                lineTo(132.51f, 100f)
                arcTo(65.62f, 65.62f, 0f, false, true, 160f, 94f)
                curveToRelative(0.65f, 0f, 1.3f, 0f, 1.95f, 0f)
                curveTo(162f, 94.7f, 162f, 95.35f, 162f, 96f)
                close()
                moveToRelative(-2f, 130f)
                arcToRelative(66.1f, 66.1f, 0f, false, true, -64.49f, -52f)
                horizontalLineTo(96f)
                arcToRelative(78.09f, 78.09f, 0f, false, false, 78f, -78f)
                curveToRelative(0f, -0.17f, 0f, -0.33f, 0f, -0.49f)
                arcTo(66f, 66f, 0f, false, true, 160f, 226f)
                close()
            }
        }.build()
        return _Intersect!!
    }

@Suppress("ObjectPropertyName")
private var _Intersect: ImageVector? = null
