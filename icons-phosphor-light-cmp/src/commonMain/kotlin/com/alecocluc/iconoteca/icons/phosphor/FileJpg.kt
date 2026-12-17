package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FileJpg: ImageVector
    get() {
        if (_FileJpg != null) {
            return _FileJpg!!
        }
        _FileJpg = ImageVector.Builder(
            name = "FileJpg",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 146f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(198f)
                horizontalLineToRelative(10f)
                arcToRelative(26f, 26f, 0f, false, false, 0f, -52f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineTo(110f)
                verticalLineTo(158f)
                horizontalLineToRelative(10f)
                arcToRelative(14f, 14f, 0f, false, true, 0f, 28f)
                close()
                moveToRelative(94f, -2f)
                verticalLineToRelative(16.87f)
                arcToRelative(6f, 6f, 0f, false, true, -1.67f, 4.15f)
                arcTo(28.06f, 28.06f, 0f, false, true, 192f, 214f)
                curveToRelative(-16.54f, 0f, -30f, -15.25f, -30f, -34f)
                reflectiveCurveToRelative(13.46f, -34f, 30f, -34f)
                arcToRelative(27.43f, 27.43f, 0f, false, true, 15.36f, 4.77f)
                arcToRelative(6f, 6f, 0f, false, true, -6.72f, 9.95f)
                arcTo(15.25f, 15.25f, 0f, false, false, 192f, 158f)
                curveToRelative(-9.93f, 0f, -18f, 9.87f, -18f, 22f)
                reflectiveCurveToRelative(8.07f, 22f, 18f, 22f)
                arcToRelative(15.75f, 15.75f, 0f, false, false, 10f, -3.73f)
                verticalLineTo(190f)
                horizontalLineToRelative(-2f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(8f)
                arcTo(6f, 6f, 0f, false, true, 214f, 184f)
                close()
                moveTo(78f, 152f)
                verticalLineToRelative(38f)
                arcToRelative(24f, 24f, 0f, false, true, -48f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveTo(212.24f, 83.76f)
                lineToRelative(-56f, -56f)
                arcTo(6f, 6f, 0f, false, false, 152f, 26f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 40f)
                verticalLineToRelative(72f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(90f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(50f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(88f)
                arcTo(6f, 6f, 0f, false, false, 212.24f, 83.76f)
                close()
                moveTo(158f, 82f)
                verticalLineTo(46.48f)
                lineTo(193.52f, 82f)
                close()
            }
        }.build()
        return _FileJpg!!
    }

@Suppress("ObjectPropertyName")
private var _FileJpg: ImageVector? = null
