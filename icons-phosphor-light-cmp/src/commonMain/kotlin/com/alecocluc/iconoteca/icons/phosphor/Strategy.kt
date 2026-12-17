package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Strategy: ImageVector
    get() {
        if (_Strategy != null) {
            return _Strategy!!
        }
        _Strategy = ImageVector.Builder(
            name = "Strategy",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(68f, 154f)
                arcToRelative(34f, 34f, 0f, true, false, 34f, 34f)
                arcTo(34f, 34f, 0f, false, false, 68f, 154f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(22f, 22f, 0f, true, true, 22f, -22f)
                arcTo(22f, 22f, 0f, false, true, 68f, 210f)
                close()
                moveTo(35.76f, 107.76f)
                lineTo(51.52f, 92f)
                lineTo(35.76f, 76.24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(60f, 83.52f)
                lineTo(75.76f, 67.76f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineTo(68.48f, 92f)
                lineToRelative(15.76f, 15.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(60f, 100.48f)
                lineTo(44.24f, 116.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                close()
                moveToRelative(184.48f, 96f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(196f, 196.48f)
                lineToRelative(-15.76f, 15.76f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(187.52f, 188f)
                lineToRelative(-15.76f, -15.76f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(196f, 179.52f)
                lineToRelative(15.76f, -15.76f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineTo(204.48f, 188f)
                close()
                moveTo(174.55f, 112.3f)
                curveToRelative(-6f, 21.66f, -24.55f, 40.38f, -45.09f, 45.52f)
                arcTo(6.14f, 6.14f, 0f, false, true, 128f, 158f)
                arcToRelative(6f, 6f, 0f, false, true, -1.46f, -11.82f)
                curveToRelative(16.29f, -4.07f, 31.62f, -19.67f, 36.44f, -37.09f)
                curveToRelative(3.33f, -12f, 3.39f, -30.24f, -15.22f, -48.85f)
                lineTo(142f, 54.48f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(150.48f)
                lineToRelative(5.76f, 5.76f)
                curveTo(174f, 69.47f, 180.45f, 91f, 174.55f, 112.3f)
                close()
            }
        }.build()
        return _Strategy!!
    }

@Suppress("ObjectPropertyName")
private var _Strategy: ImageVector? = null
