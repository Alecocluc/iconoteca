package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FileCloud: ImageVector
    get() {
        if (_FileCloud != null) {
            return _FileCloud!!
        }
        _FileCloud = ImageVector.Builder(
            name = "FileCloud",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212.24f, 83.76f)
                lineToRelative(-56f, -56f)
                arcTo(6f, 6f, 0f, false, false, 152f, 26f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 40f)
                verticalLineToRelative(88f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(90f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(50f)
                verticalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(24f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(88f)
                arcTo(6f, 6f, 0f, false, false, 212.24f, 83.76f)
                close()
                moveTo(158f, 46.48f)
                lineTo(193.52f, 82f)
                horizontalLineTo(158f)
                close()
                moveTo(108f, 130f)
                arcToRelative(50f, 50f, 0f, false, false, -46.66f, 32f)
                horizontalLineTo(60f)
                arcToRelative(34f, 34f, 0f, false, false, 0f, 68f)
                horizontalLineToRelative(48f)
                arcToRelative(50f, 50f, 0f, false, false, 0f, -100f)
                close()
                moveToRelative(0f, 88f)
                horizontalLineTo(60f)
                arcToRelative(22f, 22f, 0f, false, true, -1.65f, -43.94f)
                curveToRelative(-0.06f, 0.47f, -0.1f, 0.93f, -0.15f, 1.4f)
                arcToRelative(6f, 6f, 0f, true, false, 12f, 1.08f)
                arcTo(38.57f, 38.57f, 0f, false, true, 71.3f, 170f)
                arcToRelative(5.71f, 5.71f, 0f, false, false, 0.24f, -0.86f)
                arcTo(38f, 38f, 0f, true, true, 108f, 218f)
                close()
            }
        }.build()
        return _FileCloud!!
    }

@Suppress("ObjectPropertyName")
private var _FileCloud: ImageVector? = null
