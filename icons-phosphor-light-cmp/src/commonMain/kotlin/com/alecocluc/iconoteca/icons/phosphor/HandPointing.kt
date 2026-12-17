package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HandPointing: ImageVector
    get() {
        if (_HandPointing != null) {
            return _HandPointing!!
        }
        _HandPointing = ImageVector.Builder(
            name = "HandPointing",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188f, 90f)
                arcToRelative(25.87f, 25.87f, 0f, false, false, -14.59f, 4.49f)
                arcTo(26f, 26f, 0f, false, false, 134f, 78.1f)
                verticalLineTo(44f)
                arcToRelative(26f, 26f, 0f, false, false, -52f, 0f)
                verticalLineToRelative(87f)
                lineToRelative(-7.53f, -12.1f)
                arcToRelative(26f, 26f, 0f, false, false, -45f, 26.07f)
                lineToRelative(4.67f, 8.25f)
                curveToRelative(34f, 60f, 48.07f, 84.77f, 93.86f, 84.77f)
                arcToRelative(86.1f, 86.1f, 0f, false, false, 86f, -86f)
                verticalLineTo(116f)
                arcTo(26f, 26f, 0f, false, false, 188f, 90f)
                close()
                moveToRelative(14f, 62f)
                arcToRelative(74.09f, 74.09f, 0f, false, true, -74f, 74f)
                curveToRelative(-38.8f, 0f, -50f, -19.83f, -83.42f, -78.69f)
                lineTo(39.89f, 139f)
                lineToRelative(0f, 0f)
                arcTo(14f, 14f, 0f, false, true, 45f, 119.88f)
                arcTo(13.87f, 13.87f, 0f, false, true, 52f, 118f)
                arcToRelative(14f, 14f, 0f, false, true, 12.15f, 7f)
                lineToRelative(0.1f, 0.17f)
                lineToRelative(18.68f, 30f)
                arcTo(6f, 6f, 0f, false, false, 94f, 152f)
                verticalLineTo(44f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                verticalLineToRelative(68f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(100f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                verticalLineToRelative(20f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                close()
            }
        }.build()
        return _HandPointing!!
    }

@Suppress("ObjectPropertyName")
private var _HandPointing: ImageVector? = null
