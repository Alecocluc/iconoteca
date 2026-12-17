package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FileDoc: ImageVector
    get() {
        if (_FileDoc != null) {
            return _FileDoc!!
        }
        _FileDoc = ImageVector.Builder(
            name = "FileDoc",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(52f, 146f)
                horizontalLineTo(36f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(52f)
                arcToRelative(34f, 34f, 0f, false, false, 0f, -68f)
                close()
                moveToRelative(0f, 56f)
                horizontalLineTo(42f)
                verticalLineTo(158f)
                horizontalLineTo(52f)
                arcToRelative(22f, 22f, 0f, false, true, 0f, 44f)
                close()
                moveToRelative(168.15f, -5.46f)
                arcToRelative(6f, 6f, 0f, false, true, 0.18f, 8.48f)
                arcTo(28.06f, 28.06f, 0f, false, true, 200f, 214f)
                curveToRelative(-16.54f, 0f, -30f, -15.25f, -30f, -34f)
                reflectiveCurveToRelative(13.46f, -34f, 30f, -34f)
                arcToRelative(28.06f, 28.06f, 0f, false, true, 20.33f, 9f)
                arcToRelative(6f, 6f, 0f, false, true, -8.66f, 8.3f)
                arcTo(16.23f, 16.23f, 0f, false, false, 200f, 158f)
                curveToRelative(-9.93f, 0f, -18f, 9.87f, -18f, 22f)
                reflectiveCurveToRelative(8.07f, 22f, 18f, 22f)
                arcToRelative(16.23f, 16.23f, 0f, false, false, 11.67f, -5.28f)
                arcTo(6f, 6f, 0f, false, true, 220.15f, 196.54f)
                close()
                moveTo(128f, 146f)
                curveToRelative(-16.54f, 0f, -30f, 15.25f, -30f, 34f)
                reflectiveCurveToRelative(13.46f, 34f, 30f, 34f)
                reflectiveCurveToRelative(30f, -15.25f, 30f, -34f)
                reflectiveCurveTo(144.54f, 146f, 128f, 146f)
                close()
                moveToRelative(0f, 56f)
                curveToRelative(-9.93f, 0f, -18f, -9.87f, -18f, -22f)
                reflectiveCurveToRelative(8.07f, -22f, 18f, -22f)
                reflectiveCurveToRelative(18f, 9.87f, 18f, 22f)
                reflectiveCurveTo(137.93f, 202f, 128f, 202f)
                close()
                moveTo(48f, 118f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(90f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(50f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, -1.76f, -4.24f)
                lineToRelative(-56f, -56f)
                arcTo(6f, 6f, 0f, false, false, 152f, 26f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 40f)
                verticalLineToRelative(72f)
                arcTo(6f, 6f, 0f, false, false, 48f, 118f)
                close()
                moveTo(158f, 46.48f)
                lineTo(193.52f, 82f)
                horizontalLineTo(158f)
                close()
            }
        }.build()
        return _FileDoc!!
    }

@Suppress("ObjectPropertyName")
private var _FileDoc: ImageVector? = null
